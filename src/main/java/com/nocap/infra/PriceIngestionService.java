package com.nocap.infra;

import com.nocap.price.PriceSnapshot;
import com.nocap.price.PriceSnapshotRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class PriceIngestionService {

    private final AmazonPriceFetcher priceFetcher;
    private final PriceSnapshotRepository repository;

    public PriceIngestionService(
            AmazonPriceFetcher priceFetcher,
            PriceSnapshotRepository repository
    ) {
        this.priceFetcher = priceFetcher;
        this.repository = repository;
    }

    public PriceSnapshot ingest(String productUrl) {

        String asin = AmazonUrlParser.extractAsin(productUrl);
        String canonicalUrl = AmazonUrlParser.canonicalUrl(asin);

        double price = priceFetcher.fetchCurrentPrice(asin);

        PriceSnapshot snapshot = new PriceSnapshot(
                canonicalUrl,
                price,
                OffsetDateTime.now()
        );

        return repository.save(snapshot);
    }
}