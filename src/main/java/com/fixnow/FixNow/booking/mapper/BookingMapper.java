package com.fixnow.FixNow.booking.mapper;

import com.fixnow.FixNow.booking.dto.BookingCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingResponse;
import com.fixnow.FixNow.booking.dto.BookingUpdateRequest;
import com.fixnow.FixNow.booking.entity.Booking;

public class BookingMapper {

    public static Booking toEntity(
            BookingCreateRequest request) {

        Booking booking = new Booking();

        booking.setScheduledAt(request.getScheduledAt());
        booking.setEstimatedCost(request.getEstimatedCost());

        return booking;
    }

    public static void updateEntity(
            Booking booking,
            BookingUpdateRequest request) {

        if (request.getScheduledAt() != null) {
            booking.setScheduledAt(
                    request.getScheduledAt()
            );
        }

        if (request.getStatus() != null) {
            booking.setStatus(
                    request.getStatus()
            );
        }

        if (request.getEstimatedCost() != null) {
            booking.setEstimatedCost(
                    request.getEstimatedCost()
            );
        }

        if (request.getFinalCost() != null) {
            booking.setFinalCost(
                    request.getFinalCost()
            );
        }
    }

    public static BookingResponse toResponse(
            Booking booking) {

        BookingResponse response =
                new BookingResponse();

        response.setId(booking.getId());

        response.setServiceRequestId(
                booking.getServiceRequest().getId()
        );

        response.setCustomerId(
                booking.getCustomerProfile().getId()
        );

        response.setWorkerId(
                booking.getWorkerProfile().getId()
        );

        response.setScheduledAt(
                booking.getScheduledAt()
        );

        response.setStatus(
                booking.getStatus()
        );

        response.setEstimatedCost(
                booking.getEstimatedCost()
        );

        response.setFinalCost(
                booking.getFinalCost()
        );

        response.setCreatedAt(
                booking.getCreatedAt()
        );

        response.setUpdatedAt(
                booking.getUpdatedAt()
        );

        return response;
    }
}