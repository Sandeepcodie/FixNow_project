package com.fixnow.FixNow.review.service;

import com.fixnow.FixNow.review.dto.ReviewCreateRequest;
import com.fixnow.FixNow.review.dto.ReviewResponse;

import java.util.List;

public interface ReviewService {

    ReviewResponse createReview(
            ReviewCreateRequest request
    );

    ReviewResponse getReviewById(Long id);

    ReviewResponse getReviewByBookingId(Long bookingId);

    List<ReviewResponse> getReviewsByWorkerId(Long workerId);

    List<ReviewResponse> getReviewsByCustomerId(Long customerId);

    ReviewResponse updateReview(
            Long id,
            ReviewCreateRequest request
    );

    void deleteReview(Long id);
}