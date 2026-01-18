package com.nocap.price;

import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;

@Component
public class PriceAnalyzer {

    public PriceAnalysisResult analyze(List<PriceSnapshot> history) {

        if (history.size() < 5) {
            return new PriceAnalysisResult(
                    50,
                    "Insufficient price history to verify discount"
            );
        }

        // Sort oldest → newest
        history.sort(Comparator.comparing(PriceSnapshot::getRecordedAt));

        double median = median(history);
        double current = history.get(history.size() - 1).getPrice();

        int score = 100;
        StringBuilder explanation = new StringBuilder();

        // Fake discount detection
        if (current > median * 0.95) {
            score -= 20;
            explanation.append("Current price is close to historical average. ");
        }

        // Volatility detection
        double volatility = priceVolatility(history);
        if (volatility > 0.25) {
            score -= 30;
            explanation.append("Price shows high volatility in recent days. ");
        }

        score = Math.max(0, Math.min(100, score));

        if (explanation.isEmpty()) {
            explanation.append("Price is stable and below historical average.");
        }

        return new PriceAnalysisResult(score, explanation.toString());
    }

    private double median(List<PriceSnapshot> history) {
        List<Double> prices =
                history.stream()
                        .map(PriceSnapshot::getPrice)
                        .sorted()
                        .toList();

        int mid = prices.size() / 2;
        return prices.size() % 2 == 0
                ? (prices.get(mid - 1) + prices.get(mid)) / 2
                : prices.get(mid);
    }

    private double priceVolatility(List<PriceSnapshot> history) {
        double min = history.stream()
                .mapToDouble(PriceSnapshot::getPrice)
                .min()
                .orElse(0);

        double max = history.stream()
                .mapToDouble(PriceSnapshot::getPrice)
                .max()
                .orElse(0);

        return (max - min) / Math.max(min, 1);
    }
}
