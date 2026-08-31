package com.fixnow.FixNow.booking.controller;

import com.fixnow.FixNow.booking.dto.BookingCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingResponse;
import com.fixnow.FixNow.booking.dto.BookingUpdateRequest;
import com.fixnow.FixNow.booking.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @RequestBody BookingCreateRequest request) {

        BookingResponse response =
                bookingService.createBooking(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.getBookingById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings()
        );
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<BookingResponse>>
    getCustomerBookings(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                bookingService.getCustomerBookings(customerId)
        );
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<BookingResponse>>
    getWorkerBookings(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                bookingService.getWorkerBookings(workerId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingResponse> updateBooking(
            @PathVariable Long id,
            @RequestBody BookingUpdateRequest request) {

        return ResponseEntity.ok(
                bookingService.updateBooking(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable Long id) {

        bookingService.cancelBooking(id);

        return ResponseEntity.noContent().build();
    }
}