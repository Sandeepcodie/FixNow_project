package com.fixnow.FixNow.booking.mapper;

import com.fixnow.FixNow.booking.dto.BookingStatusHistoryCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingStatusHistoryResponse;
import com.fixnow.FixNow.booking.entity.BookingStatusHistory;

public class BookingStatusHistoryMapper {

    public static BookingStatusHistoryResponse toResponse(
            BookingStatusHistory history) {

        BookingStatusHistoryResponse response =
                new BookingStatusHistoryResponse();

        response.setId(history.getId());

        response.setBookingId(
                history.getBooking().getId()
        );

        response.setStatus(
                history.getStatus()
        );

        response.setChangedByUserId(
                history.getChangedByUser().getId()
        );

        response.setChangedAt(
                history.getChangedAt()
        );

        response.setNotes(
                history.getNotes()
        );

        return response;
    }
}