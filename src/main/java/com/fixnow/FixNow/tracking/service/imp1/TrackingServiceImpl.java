package com.fixnow.FixNow.tracking.service.imp1;

import com.fixnow.FixNow.booking.entity.Booking;
import com.fixnow.FixNow.booking.repository.BookingRepository;
import com.fixnow.FixNow.tracking.dto.TrackingCreateRequest;
import com.fixnow.FixNow.tracking.dto.TrackingResponse;
import com.fixnow.FixNow.tracking.dto.TrackingUpdateRequest;
import com.fixnow.FixNow.tracking.entity.Tracking;
import com.fixnow.FixNow.tracking.mapper.TrackingMapper;
import com.fixnow.FixNow.tracking.repository.TrackingRepository;
import com.fixnow.FixNow.tracking.service.TrackingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TrackingServiceImpl implements TrackingService {

    private final TrackingRepository trackingRepository;
    private final BookingRepository bookingRepository;

    public TrackingServiceImpl(
            TrackingRepository trackingRepository,
            BookingRepository bookingRepository
    ) {
        this.trackingRepository = trackingRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public TrackingResponse createTracking(
            TrackingCreateRequest request) {

        Booking booking =
                bookingRepository.findById(
                        request.getBookingId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with id: "
                                        + request.getBookingId()
                        )
                );

        if (trackingRepository
                .findByBookingId(request.getBookingId())
                .isPresent()) {

            throw new RuntimeException(
                    "Tracking already exists for booking id: "
                            + request.getBookingId()
            );
        }

        Tracking tracking = new Tracking();

        tracking.setBooking(booking);

        tracking.setStatus("NOT_STARTED");

        tracking.setCreatedAt(
                LocalDateTime.now()
        );

        Tracking saved =
                trackingRepository.save(tracking);

        return TrackingMapper.toResponse(saved);
    }

    @Override
    public TrackingResponse getTrackingById(Long id) {

        Tracking tracking =
                trackingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking not found with id: "
                                                + id
                                )
                        );

        return TrackingMapper.toResponse(tracking);
    }

    @Override
    public TrackingResponse getTrackingByBookingId(
            Long bookingId) {

        Tracking tracking =
                trackingRepository.findByBookingId(bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking not found for booking id: "
                                                + bookingId
                                )
                        );

        return TrackingMapper.toResponse(tracking);
    }

    @Override
    public TrackingResponse updateTracking(
            Long id,
            TrackingUpdateRequest request) {

        Tracking tracking =
                trackingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking not found with id: "
                                                + id
                                )
                        );

        String status = request.getStatus();

        tracking.setStatus(status);

        if ("IN_PROGRESS".equals(status)
                && tracking.getStartedAt() == null) {

            tracking.setStartedAt(
                    LocalDateTime.now()
            );
        }

        if ("COMPLETED".equals(status)
                && tracking.getEndedAt() == null) {

            tracking.setEndedAt(
                    LocalDateTime.now()
            );
        }

        Tracking updated =
                trackingRepository.save(tracking);
        return TrackingMapper.toResponse(updated);
    }

    @Override
    public TrackingResponse startTracking(Long bookingId) {

        Tracking tracking =
                trackingRepository.findByBookingId(bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking not found for booking id: "
                                                + bookingId
                                )
                        );

        if ("COMPLETED".equals(tracking.getStatus())) {

            throw new RuntimeException(
                    "Tracking is already completed"
            );
        }

        tracking.setStatus("IN_PROGRESS");

        if (tracking.getStartedAt() == null) {

            tracking.setStartedAt(
                    LocalDateTime.now()
            );
        }

        Tracking updated =
                trackingRepository.save(tracking);

        return TrackingMapper.toResponse(updated);
    }

    @Override
    public TrackingResponse completeTracking(Long bookingId) {

        Tracking tracking =
                trackingRepository.findByBookingId(bookingId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking not found for booking id: "
                                                + bookingId
                                )
                        );

        if ("NOT_STARTED".equals(tracking.getStatus())) {

            throw new RuntimeException(
                    "Tracking has not started yet"
            );
        }

        if ("COMPLETED".equals(tracking.getStatus())) {

            throw new RuntimeException(
                    "Tracking is already completed"
            );
        }

        tracking.setStatus("COMPLETED");

        if (tracking.getEndedAt() == null) {

            tracking.setEndedAt(
                    LocalDateTime.now()
            );
        }

        Tracking updated =
                trackingRepository.save(tracking);

        return TrackingMapper.toResponse(updated);
    }
}