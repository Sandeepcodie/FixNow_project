package com.fixnow.FixNow.worker.mapper;

import com.fixnow.FixNow.worker.dto.WorkerLocationResponse;
import com.fixnow.FixNow.worker.entity.WorkerLocation;

public class WorkerLocationMapper {

    private WorkerLocationMapper() {
    }

    public static WorkerLocationResponse toResponse(
            WorkerLocation location) {

        WorkerLocationResponse response =
                new WorkerLocationResponse();

        response.setId(location.getId());

        response.setWorkerId(
                location.getWorker().getId()
        );

        response.setLatitude(
                location.getLatitude()
        );

        response.setLongitude(
                location.getLongitude()
        );

        response.setUpdatedAt(
                location.getUpdatedAt()
        );

        return response;
    }
}