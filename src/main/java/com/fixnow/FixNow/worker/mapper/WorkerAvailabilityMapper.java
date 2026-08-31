package com.fixnow.FixNow.worker.mapper;

import com.fixnow.FixNow.worker.dto.WorkerAvailabilityResponse;
import com.fixnow.FixNow.worker.entity.WorkerAvailability;

public class WorkerAvailabilityMapper {

    private WorkerAvailabilityMapper() {
    }

    public static WorkerAvailabilityResponse toResponse(
            WorkerAvailability availability) {

        WorkerAvailabilityResponse response =
                new WorkerAvailabilityResponse();

        response.setId(availability.getId());

        response.setWorkerId(
                availability.getWorker().getId()
        );

        response.setDayOfWeek(
                availability.getDayOfWeek()
        );

        response.setStartTime(
                availability.getStartTime()
        );

        response.setEndTime(
                availability.getEndTime()
        );

        response.setAvailable(
                availability.getAvailable()
        );

        response.setCreatedAt(
                availability.getCreatedAt()
        );

        response.setUpdatedAt(
                availability.getUpdatedAt()
        );

        return response;
    }
}