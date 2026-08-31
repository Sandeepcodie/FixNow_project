package com.fixnow.FixNow.service.service;

import com.fixnow.FixNow.service.dto.WorkerServiceCreateRequest;
import com.fixnow.FixNow.service.dto.WorkerServiceResponse;
import com.fixnow.FixNow.service.dto.WorkerServiceUpdateRequest;

import java.util.List;

public interface WorkerServiceService {

    WorkerServiceResponse createWorkerService(
            WorkerServiceCreateRequest request
    );

    WorkerServiceResponse getWorkerServiceById(Long id);

    List<WorkerServiceResponse> getWorkerServicesByWorkerId(
            Long workerId
    );

    WorkerServiceResponse updateWorkerService(
            Long id,
            WorkerServiceUpdateRequest request
    );

    void deleteWorkerService(Long id);
}