package com.fixnow.FixNow.review.repository;

import com.fixnow.FixNow.review.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    Optional<Review> findByBookingId(Long bookingId);

    List<Review> findByWorkerId(Long workerId);

    List<Review> findByCustomerId(Long customerId);
}