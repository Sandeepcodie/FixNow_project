package com.fixnow.FixNow.booking.service;

import com.fixnow.FixNow.booking.dto.BookingStatusHistoryCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingStatusHistoryResponse;

import java.util.List;

public interface BookingStatusHistoryService {

    BookingStatusHistoryResponse createHistory(
            BookingStatusHistoryCreateRequest request
    );

    List<BookingStatusHistoryResponse> getBookingHistory(
            Long bookingId
    );
}