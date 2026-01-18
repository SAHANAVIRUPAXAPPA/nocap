package com.nocap.verdict;

import com.nocap.auth.Plan;
import com.nocap.infra.PriceIngestionService;
import com.nocap.price.PriceAnalysisResult;
import com.nocap.price.PriceAnalyzer;
import com.nocap.price.PriceSnapshot;
import com.nocap.price.PriceSnapshotRepository;
import com.nocap.review.ReviewAnalyzer;
import com.nocap.review.ReviewSummary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class VerdictEngine {

    private static final long CACHE_TTL_SECONDS = 3600;

    private final PriceAnalyzer priceAnalyzer;
    private final ReviewAnalyzer reviewAnalyzer;
    private final RedisTemplate<String, Object> redisTemplate;
    private final PriceIngestionService priceIngestionService;
    private final PriceSnapshotRepository priceSnapshotRepository;

    public VerdictEngine(
            PriceAnalyzer priceAnalyzer,
            ReviewAnalyzer reviewAnalyzer,
            RedisTemplate<String, Object> redisTemplate,
            PriceIngestionService priceIngestionService,
            PriceSnapshotRepository priceSnapshotRepository
    ) {
        this.priceAnalyzer = priceAnalyzer;
        this.reviewAnalyzer = reviewAnalyzer;
        this.redisTemplate = redisTemplate;
        this.priceIngestionService = priceIngestionService;
        this.priceSnapshotRepository = priceSnapshotRepository;
    }

    public VerdictResult analyze(String url, boolean fresh, Plan plan) {

        // 🔒 Monetization rule
        if (plan == Plan.FREE && fresh) {
            throw new IllegalStateException("Fresh analysis requires PRO plan");
        }

        String cacheKey = "nocap:analysis:" + plan + ":" + url;

        // 1️⃣ Cache read (safe)
        if (!fresh && redisTemplate != null) {
            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached instanceof VerdictResult) {
                return (VerdictResult) cached;
            }
        }

        // 2️⃣ Ingest price snapshot
        priceIngestionService.ingest(url);

        // 3️⃣ Fetch price history
        List<PriceSnapshot> history =
                priceSnapshotRepository
                        .findTop30ByProductUrlOrderByRecordedAtDesc(url);

        // 4️⃣ Analyze
        PriceAnalysisResult priceResult =
                priceAnalyzer.analyze(history);

        ReviewSummary reviewResult =
                reviewAnalyzer.analyze(List.of());

        int reviewTrustScore = reviewResult.getTrustScore();

        VerdictType verdict =
                priceResult.dealTruthScore() >= 70 && reviewTrustScore >= 70
                        ? VerdictType.BUY
                        : VerdictType.WAIT;

        VerdictResult result = new VerdictResult(
                verdict,
                priceResult.dealTruthScore(),
                reviewTrustScore,
                priceResult.explanation()
        );

        // 5️⃣ Cache write (safe)
        if (redisTemplate != null) {
            redisTemplate.opsForValue().set(
                    cacheKey,
                    result,
                    CACHE_TTL_SECONDS,
                    TimeUnit.SECONDS
            );
        }

        return result;
    }
}
