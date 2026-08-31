package com.fixnow.FixNow.booking.repository;

import com.fixnow.FixNow.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByCustomerProfileId(Long customerId);

    List<Booking> findByWorkerProfileId(Long workerId);

    boolean existsByServiceRequestId(Long serviceRequestId);
}