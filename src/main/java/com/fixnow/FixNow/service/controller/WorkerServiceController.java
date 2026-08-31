package com.fixnow.FixNow.service.controller;

import com.fixnow.FixNow.service.dto.WorkerServiceCreateRequest;
import com.fixnow.FixNow.service.dto.WorkerServiceResponse;
import com.fixnow.FixNow.service.dto.WorkerServiceUpdateRequest;
import com.fixnow.FixNow.service.service.WorkerServiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/worker-services")
public class WorkerServiceController {

    private final WorkerServiceService workerServiceService;

    public WorkerServiceController(
            WorkerServiceService workerServiceService
    ) {
        this.workerServiceService = workerServiceService;
    }

    @PostMapping
    public ResponseEntity<WorkerServiceResponse> createWorkerService(
            @Valid @RequestBody WorkerServiceCreateRequest request
    ) {

        WorkerServiceResponse response =
                workerServiceService.createWorkerService(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkerServiceResponse> getWorkerServiceById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                workerServiceService.getWorkerServiceById(id)
        );
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<WorkerServiceResponse>>
    getWorkerServicesByWorkerId(
            @PathVariable Long workerId
    ) {

        return ResponseEntity.ok(
                workerServiceService
                        .getWorkerServicesByWorkerId(workerId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkerServiceResponse> updateWorkerService(
            @PathVariable Long id,
            @Valid @RequestBody WorkerServiceUpdateRequest request
    ) {

        return ResponseEntity.ok(
                workerServiceService.updateWorkerService(
                        id,
                        request
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkerService(
            @PathVariable Long id
    ) {

        workerServiceService.deleteWorkerService(id);

        return ResponseEntity.noContent().build();
    }
}