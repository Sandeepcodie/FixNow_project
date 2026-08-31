package com.fixnow.FixNow.review.service.imp1;

import com.fixnow.FixNow.booking.entity.Booking;
import com.fixnow.FixNow.booking.repository.BookingRepository;
import com.fixnow.FixNow.Identity.entity.CustomerProfile;
import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import com.fixnow.FixNow.Identity.repository.CustomerProfileRepository;
import com.fixnow.FixNow.Identity.repository.WorkerProfileRepository;
import com.fixnow.FixNow.review.dto.ReviewCreateRequest;
import com.fixnow.FixNow.review.dto.ReviewResponse;
import com.fixnow.FixNow.review.entity.Review;
import com.fixnow.FixNow.review.mapper.ReviewMapper;
import com.fixnow.FixNow.review.repository.ReviewRepository;
import com.fixnow.FixNow.review.service.ReviewService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public ReviewServiceImpl(
            ReviewRepository reviewRepository,
            BookingRepository bookingRepository,
            CustomerProfileRepository customerProfileRepository,
            WorkerProfileRepository workerProfileRepository
    ) {
        this.reviewRepository = reviewRepository;
        this.bookingRepository = bookingRepository;
        this.customerProfileRepository = customerProfileRepository;
        this.workerProfileRepository = workerProfileRepository;
    }

    @Override
    public ReviewResponse createReview(
            ReviewCreateRequest request) {

        // 1. Find booking
        Booking booking =
                bookingRepository.findById(
                        request.getBookingId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with id: "
                                        + request.getBookingId()
                        )
                );

        // 2. Booking must be completed
        if (!"COMPLETED".equals(booking.getStatus())) {

            throw new RuntimeException(
                    "Review can only be created for a completed booking"
            );
        }

        // 3. Check duplicate review
        if (reviewRepository
                .findByBookingId(request.getBookingId())
                .isPresent()) {

            throw new RuntimeException(
                    "Review already exists for booking id: "
                            + request.getBookingId()
            );
        }

        // 4. Find customer
        CustomerProfile customer =
                customerProfileRepository.findById(
                        request.getCustomerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with id: "
                                        + request.getCustomerId()
                        )
                );

        // 5. Customer must belong to booking
        if (!booking.getCustomerProfile()
                .getId()
                .equals(customer.getId())) {

            throw new RuntimeException(
                    "Customer does not belong to this booking"
            );
        }

        // 6. Find worker
        WorkerProfile worker =
                workerProfileRepository.findById(
                        request.getWorkerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Worker not found with id: "
                                        + request.getWorkerId()
                        )
                );

        // 7. Worker must belong to booking
        if (!booking.getWorkerProfile()
                .getId()
                .equals(worker.getId())) {

            throw new RuntimeException(
                    "Worker does not belong to this booking"
            );
        }

        // 8. Validate rating
        if (request.getRating() == null ||
                request.getRating() < 1 ||
                request.getRating() > 5) {

            throw new RuntimeException(
                    "Rating must be between 1 and 5"
            );
        }

        // 9. Create Review
        Review review = new Review();

        review.setBooking(booking);
        review.setCustomer(customer);
        review.setWorker(worker);

        review.setRating(
                request.getRating()
        );

        review.setComment(
                request.getComment()
        );

        LocalDateTime now = LocalDateTime.now();

        review.setCreatedAt(now);
        review.setUpdatedAt(now);

        // 10. Save
        Review saved =
                reviewRepository.save(review);

        // 11. Entity → Response
        return ReviewMapper.toResponse(saved);
    }

    @Override
    public ReviewResponse getReviewById(Long id) {

        Review review =
                reviewRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Review not found with id: "
                                                + id
                                )
                        );

        return ReviewMapper.toResponse(review);
    }

    @Override
    public ReviewResponse getReviewByBookingId(
            Long bookingId) {
        Review review =
                reviewRepository.findByBookingId(bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Review not found for booking id: "
                                                + bookingId
                                )
                        );

        return ReviewMapper.toResponse(review);
    }

    @Override
    public List<ReviewResponse> getReviewsByWorkerId(
            Long workerId) {

        return reviewRepository
                .findByWorkerId(workerId)
                .stream()
                .map(ReviewMapper::toResponse)
                .toList();
    }

    @Override
    public List<ReviewResponse> getReviewsByCustomerId(
            Long customerId) {

        return reviewRepository
                .findByCustomerId(customerId)
                .stream()
                .map(ReviewMapper::toResponse)
                .toList();
    }

    @Override
    public ReviewResponse updateReview(
            Long id,
            ReviewCreateRequest request) {

        Review review =
                reviewRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Review not found with id: "
                                                + id
                                )
                        );
        if (request.getRating() == null ||
                request.getRating() < 1 ||
                request.getRating() > 5) {

            throw new RuntimeException(
                    "Rating must be between 1 and 5"
            );
        }

        review.setRating(
                request.getRating()
        );

        review.setComment(
                request.getComment()
        );

        review.setUpdatedAt(
                LocalDateTime.now()
        );

        Review updated =
                reviewRepository.save(review);

        return ReviewMapper.toResponse(updated);
    }

    @Override
    public void deleteReview(Long id) {

        Review review =
                reviewRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Review not found with id: "
                                                + id
                                )
                        );

        reviewRepository.delete(review);
    }
}