package com.nocap.price;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;

public interface PriceSnapshotRepository
        extends JpaRepository<PriceSnapshot, Long> {

    List<PriceSnapshot> findTop30ByProductUrlOrderByRecordedAtDesc(
            String productUrl
    );

    List<PriceSnapshot> findByProductUrlAndRecordedAtAfter(
            String productUrl,
            OffsetDateTime after
    );
}
