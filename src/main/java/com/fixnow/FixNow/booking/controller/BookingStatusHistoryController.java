package com.fixnow.FixNow.booking.controller;

import com.fixnow.FixNow.booking.dto.BookingStatusHistoryCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingStatusHistoryResponse;
import com.fixnow.FixNow.booking.service.BookingStatusHistoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/booking-status-history")
public class BookingStatusHistoryController {

    private final BookingStatusHistoryService historyService;

    public BookingStatusHistoryController(
            BookingStatusHistoryService historyService) {
        this.historyService = historyService;
    }

    @PostMapping
    public ResponseEntity<BookingStatusHistoryResponse> createHistory(
            @RequestBody BookingStatusHistoryCreateRequest request) {

        BookingStatusHistoryResponse response =
                historyService.createHistory(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<BookingStatusHistoryResponse>>
    getBookingHistory(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                historyService.getBookingHistory(bookingId)
        );
    }
}