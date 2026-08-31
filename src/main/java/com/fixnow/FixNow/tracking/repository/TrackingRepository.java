package com.fixnow.FixNow.tracking.repository;

import com.fixnow.FixNow.tracking.entity.Tracking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrackingRepository
        extends JpaRepository<Tracking, Long> {

    Optional<Tracking> findByBookingId(Long bookingId);
}