package com.nocap.price;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(
        name = "price_snapshots",
        indexes = {
                @Index(name = "idx_price_product_time", columnList = "productUrl, recordedAt")
        }
)
public class PriceSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String productUrl;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private OffsetDateTime recordedAt;

    // JPA requires a no-arg constructor
    protected PriceSnapshot() {}

    // ✅ THIS IS THE MISSING CONSTRUCTOR
    public PriceSnapshot(String productUrl, double price, OffsetDateTime recordedAt) {
        this.productUrl = productUrl;
        this.price = price;
        this.recordedAt = recordedAt;
    }

    // Getters (used by analyzer)
    public String getProductUrl() {
        return productUrl;
    }

    public double getPrice() {
        return price;
    }

    public OffsetDateTime getRecordedAt() {
        return recordedAt;
    }
}
