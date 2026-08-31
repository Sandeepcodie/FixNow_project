package com.fixnow.FixNow.review.controller;

import com.fixnow.FixNow.review.dto.ReviewCreateRequest;
import com.fixnow.FixNow.review.dto.ReviewResponse;
import com.fixnow.FixNow.review.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> createReview(
            @RequestBody ReviewCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reviewService.createReview(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponse> getReviewById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                reviewService.getReviewById(id)
        );
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<ReviewResponse> getReviewByBookingId(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                reviewService.getReviewByBookingId(bookingId)
        );
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByWorkerId(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                reviewService.getReviewsByWorkerId(workerId)
        );
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByCustomerId(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                reviewService.getReviewsByCustomerId(customerId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long id,
            @RequestBody ReviewCreateRequest request) {

        return ResponseEntity.ok(
                reviewService.updateReview(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(
            @PathVariable Long id) {

        reviewService.deleteReview(id);

        return ResponseEntity.noContent().build();
    }
}