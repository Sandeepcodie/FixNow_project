package com.fixnow.FixNow.worker.service;

import com.fixnow.FixNow.worker.dto.WorkerLocationCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerLocationResponse;
import com.fixnow.FixNow.worker.dto.WorkerLocationUpdateRequest;

public interface WorkerLocationService {

    WorkerLocationResponse createLocation(
            WorkerLocationCreateRequest request
    );

    WorkerLocationResponse getWorkerLocation(
            Long workerId
    );

    WorkerLocationResponse updateLocation(
            Long workerId,
            WorkerLocationUpdateRequest request
    );
}