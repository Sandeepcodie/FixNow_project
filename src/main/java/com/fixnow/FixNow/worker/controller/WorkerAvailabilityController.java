package com.fixnow.FixNow.worker.controller;

import com.fixnow.FixNow.worker.dto.WorkerAvailabilityCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityResponse;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityUpdateRequest;
import com.fixnow.FixNow.worker.service.WorkerAvailabilityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/worker-availabilities")
public class WorkerAvailabilityController {

    private final WorkerAvailabilityService availabilityService;

    public WorkerAvailabilityController(
            WorkerAvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @PostMapping
    public ResponseEntity<WorkerAvailabilityResponse> createAvailability(
            @RequestBody WorkerAvailabilityCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(availabilityService.createAvailability(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkerAvailabilityResponse> getAvailabilityById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                availabilityService.getAvailabilityById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<WorkerAvailabilityResponse>>
    getAllAvailability() {

        return ResponseEntity.ok(
                availabilityService.getAllAvailability()
        );
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<WorkerAvailabilityResponse>>
    getWorkerAvailability(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                availabilityService.getWorkerAvailability(workerId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkerAvailabilityResponse>
    updateAvailability(
            @PathVariable Long id,
            @RequestBody WorkerAvailabilityUpdateRequest request) {

        return ResponseEntity.ok(
                availabilityService.updateAvailability(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAvailability(
            @PathVariable Long id) {

        availabilityService.deleteAvailability(id);

        return ResponseEntity.noContent().build();
    }
}