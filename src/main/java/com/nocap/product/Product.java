package com.nocap.product;

import jakarta.persistence.*;

@Entity
@Table(
    name = "products",
    indexes = @Index(name = "idx_product_url", columnList = "url", unique = true)
)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 512)
    private String url;

    protected Product() {
        // JPA only
    }

    public Product(String url) {
        this.url = url;
    }

    // =========================
    // GETTERS (FIX WARNING)
    // =========================

    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }
}
