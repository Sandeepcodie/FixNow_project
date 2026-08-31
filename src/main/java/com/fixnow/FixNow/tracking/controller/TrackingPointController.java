package com.fixnow.FixNow.tracking.controller;

import com.fixnow.FixNow.tracking.dto.TrackingPointCreateRequest;
import com.fixnow.FixNow.tracking.dto.TrackingPointResponse;
import com.fixnow.FixNow.tracking.service.TrackingPointService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tracking-points")
public class TrackingPointController {

    private final TrackingPointService trackingPointService;

    public TrackingPointController(
            TrackingPointService trackingPointService) {
        this.trackingPointService = trackingPointService;
    }

    @PostMapping
    public ResponseEntity<TrackingPointResponse> createTrackingPoint(
            @RequestBody TrackingPointCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        trackingPointService.createTrackingPoint(request)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackingPointResponse> getTrackingPointById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                trackingPointService.getTrackingPointById(id)
        );
    }

    @GetMapping("/tracking/{trackingId}")
    public ResponseEntity<List<TrackingPointResponse>>
    getTrackingPointsByTrackingId(
            @PathVariable Long trackingId) {

        return ResponseEntity.ok(
                trackingPointService
                        .getTrackingPointsByTrackingId(trackingId)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrackingPoint(
            @PathVariable Long id) {

        trackingPointService.deleteTrackingPoint(id);

        return ResponseEntity.noContent().build();
    }
}