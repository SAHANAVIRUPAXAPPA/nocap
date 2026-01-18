package com.nocap.verdict;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
    name = "analysis_results",
    indexes = @Index(
        name = "idx_analysis_url_time",
        columnList = "productUrl, analyzedAt"
    )
)
public class AnalysisResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productUrl;

    private int dealScore;
    private int reviewScore;

    @Enumerated(EnumType.STRING)
    private VerdictType verdict;

    private Instant analyzedAt;

    protected AnalysisResult() {
        // JPA
    }

    public AnalysisResult(
            String productUrl,
            int dealScore,
            int reviewScore,
            VerdictType verdict
    ) {
        this.productUrl = productUrl;
        this.dealScore = dealScore;
        this.reviewScore = reviewScore;
        this.verdict = verdict;
        this.analyzedAt = Instant.now();
    }

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getProductUrl() {
        return productUrl;
    }

    public int getDealScore() {
        return dealScore;
    }

    public int getReviewScore() {
        return reviewScore;
    }

    public VerdictType getVerdict() {
        return verdict;
    }

    public Instant getAnalyzedAt() {
        return analyzedAt;
    }
}
