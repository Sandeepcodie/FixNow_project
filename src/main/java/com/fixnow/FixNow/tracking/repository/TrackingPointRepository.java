package com.fixnow.FixNow.tracking.repository;

import com.fixnow.FixNow.tracking.entity.TrackingPoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackingPointRepository
        extends JpaRepository<TrackingPoint, Long> {

    List<TrackingPoint> findByTrackingIdOrderByRecordedAtAsc(
            Long trackingId
    );
}