package com.fixnow.FixNow.review.mapper;

import com.fixnow.FixNow.review.dto.ReviewResponse;
import com.fixnow.FixNow.review.entity.Review;

public class ReviewMapper {

    private ReviewMapper() {
    }

    public static ReviewResponse toResponse(
            Review review) {

        ReviewResponse response =
                new ReviewResponse();

        response.setId(review.getId());

        response.setBookingId(
                review.getBooking().getId()
        );

        response.setCustomerId(
                review.getCustomer().getId()
        );

        response.setWorkerId(
                review.getWorker().getId()
        );

        response.setRating(
                review.getRating()
        );

        response.setComment(
                review.getComment()
        );

        response.setCreatedAt(
                review.getCreatedAt()
        );

        response.setUpdatedAt(
                review.getUpdatedAt()
        );

        return response;
    }
}