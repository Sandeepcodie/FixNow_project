package com.fixnow.FixNow.tracking.controller;

import com.fixnow.FixNow.tracking.dto.TrackingCreateRequest;
import com.fixnow.FixNow.tracking.dto.TrackingResponse;
import com.fixnow.FixNow.tracking.dto.TrackingUpdateRequest;
import com.fixnow.FixNow.tracking.service.TrackingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tracking")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(
            TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @PostMapping
    public ResponseEntity<TrackingResponse> createTracking(
            @RequestBody TrackingCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        trackingService.createTracking(request)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackingResponse> getTrackingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                trackingService.getTrackingById(id)
        );
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<TrackingResponse>
    getTrackingByBookingId(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                trackingService.getTrackingByBookingId(
                        bookingId
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrackingResponse> updateTracking(
            @PathVariable Long id,
            @RequestBody TrackingUpdateRequest request) {

        return ResponseEntity.ok(
                trackingService.updateTracking(
                        id,
                        request
                )
        );
    }

    @PostMapping("/booking/{bookingId}/start")
    public ResponseEntity<TrackingResponse> startTracking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                trackingService.startTracking(bookingId)
        );
    }

    @PostMapping("/booking/{bookingId}/complete")
    public ResponseEntity<TrackingResponse> completeTracking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                trackingService.completeTracking(bookingId)
        );
    }
}