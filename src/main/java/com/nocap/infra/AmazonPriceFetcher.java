package com.nocap.infra;

import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class AmazonPriceFetcher {

    /**
     * SAFE STUB:
     * Replace later with HTML parsing / API / Lambda fetch
     */
    public double fetchCurrentPrice(String productUrl) {

        // Simulated realistic price
        return ThreadLocalRandom.current().nextDouble(499.0, 2999.0);
    }
}
