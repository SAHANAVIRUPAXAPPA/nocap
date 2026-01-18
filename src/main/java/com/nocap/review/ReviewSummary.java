package com.nocap.review;

import java.util.List;

public class ReviewSummary {

    private final int trustScore;
    private final List<String> pros;
    private final List<String> cons;

    public ReviewSummary(int trustScore, List<String> pros, List<String> cons) {
        this.trustScore = trustScore;
        this.pros = pros;
        this.cons = cons;
    }

    public int getTrustScore() {
        return trustScore;
    }

    public List<String> getPros() {
        return pros;
    }

    public List<String> getCons() {
        return cons;
    }
}
