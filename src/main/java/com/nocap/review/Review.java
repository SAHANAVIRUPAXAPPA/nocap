package com.nocap.review;

public class Review {

    private final String text;
    private final int rating; // 1–5
    private final boolean verifiedPurchase;

    public Review(String text, int rating, boolean verifiedPurchase) {
        this.text = text;
        this.rating = rating;
        this.verifiedPurchase = verifiedPurchase;
    }

    public String getText() {
        return text;
    }

    public int getRating() {
        return rating;
    }

    public boolean isVerifiedPurchase() {
        return verifiedPurchase;
    }
}
