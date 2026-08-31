package com.fixnow.FixNow.worker.service;

import com.fixnow.FixNow.worker.dto.WorkerAvailabilityCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityResponse;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityUpdateRequest;

import java.util.List;

public interface WorkerAvailabilityService {

    WorkerAvailabilityResponse createAvailability(
            WorkerAvailabilityCreateRequest request
    );

    WorkerAvailabilityResponse getAvailabilityById(
            Long id
    );

    List<WorkerAvailabilityResponse> getAllAvailability();

    List<WorkerAvailabilityResponse> getWorkerAvailability(
            Long workerId
    );

    WorkerAvailabilityResponse updateAvailability(
            Long id,
            WorkerAvailabilityUpdateRequest request
    );

    void deleteAvailability(Long id);
}