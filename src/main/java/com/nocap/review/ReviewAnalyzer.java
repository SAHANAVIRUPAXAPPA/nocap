package com.nocap.review;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ReviewAnalyzer {

    public ReviewSummary analyze(List<Review> reviews) {

        if (reviews == null || reviews.isEmpty()) {
            return new ReviewSummary(
                    50,
                    List.of(),
                    List.of("No reviews available")
            );
        }

        int suspicious = 0;
        int verified = 0;
        int total = reviews.size();

        List<String> pros = new ArrayList<>();
        List<String> cons = new ArrayList<>();

        for (Review r : reviews) {

            if (r.isVerifiedPurchase()) {
                verified++;
            }

            if (r.getText().length() < 15) {
                suspicious++; // “Good product”
            }

            if (r.getRating() >= 4) {
                pros.add(trim(r.getText()));
            } else if (r.getRating() <= 2) {
                cons.add(trim(r.getText()));
            }
        }

        int trustScore = computeScore(total, verified, suspicious);

        return new ReviewSummary(
                trustScore,
                pros.stream().limit(3).toList(),
                cons.stream().limit(3).toList()
        );
    }

    // ======================

    private int computeScore(int total, int verified, int suspicious) {

        double verifiedRatio = (double) verified / total;
        double suspiciousRatio = (double) suspicious / total;

        int score = 100;

        if (verifiedRatio < 0.5) score -= 30;
        if (suspiciousRatio > 0.3) score -= 30;

        return Math.max(score, 20);
    }

    private String trim(String text) {
        return text.length() > 120
                ? text.substring(0, 120) + "..."
                : text;
    }
}
