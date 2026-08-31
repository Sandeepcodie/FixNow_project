package com.fixnow.FixNow.booking.service;

import com.fixnow.FixNow.booking.dto.BookingCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingResponse;
import com.fixnow.FixNow.booking.dto.BookingUpdateRequest;

import java.util.List;

public interface BookingService {

    BookingResponse createBooking(
            BookingCreateRequest request
    );

    BookingResponse getBookingById(Long id);

    List<BookingResponse> getAllBookings();

    List<BookingResponse> getCustomerBookings(Long customerId);

    List<BookingResponse> getWorkerBookings(Long workerId);

    BookingResponse updateBooking(
            Long id,
            BookingUpdateRequest request
    );

    void cancelBooking(Long id);
}