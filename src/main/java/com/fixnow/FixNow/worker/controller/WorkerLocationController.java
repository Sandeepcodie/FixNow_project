package com.fixnow.FixNow.worker.controller;

import com.fixnow.FixNow.worker.dto.WorkerLocationCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerLocationResponse;
import com.fixnow.FixNow.worker.dto.WorkerLocationUpdateRequest;
import com.fixnow.FixNow.worker.service.WorkerLocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/worker-locations")
public class WorkerLocationController {

    private final WorkerLocationService locationService;

    public WorkerLocationController(
            WorkerLocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<WorkerLocationResponse> createLocation(
            @RequestBody WorkerLocationCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(locationService.createLocation(request));
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<WorkerLocationResponse> getWorkerLocation(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                locationService.getWorkerLocation(workerId)
        );
    }

    @PutMapping("/worker/{workerId}")
    public ResponseEntity<WorkerLocationResponse> updateLocation(
            @PathVariable Long workerId,
            @RequestBody WorkerLocationUpdateRequest request) {

        return ResponseEntity.ok(
                locationService.updateLocation(
                        workerId,
                        request
                )
        );
    }
}