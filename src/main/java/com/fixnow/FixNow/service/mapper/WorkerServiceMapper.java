package com.fixnow.FixNow.service.mapper;

import com.fixnow.FixNow.service.dto.WorkerServiceCreateRequest;
import com.fixnow.FixNow.service.dto.WorkerServiceResponse;
import com.fixnow.FixNow.service.dto.WorkerServiceUpdateRequest;
import com.fixnow.FixNow.service.entity.WorkerService;

import java.time.LocalDateTime;

public class WorkerServiceMapper {

    public static WorkerService toEntity(
            WorkerServiceCreateRequest request) {

        WorkerService workerService = new WorkerService();

        workerService.setPrice(request.getPrice());

        LocalDateTime now = LocalDateTime.now();
        workerService.setCreatedAt(now);
        workerService.setUpdatedAt(now);

        return workerService;
    }

    public static void updateEntity(
            WorkerService workerService,
            WorkerServiceUpdateRequest request) {

        workerService.setPrice(request.getPrice());
        workerService.setUpdatedAt(LocalDateTime.now());
    }

    public static WorkerServiceResponse toResponse(
            WorkerService workerService) {

        WorkerServiceResponse response =
                new WorkerServiceResponse();

        response.setId(workerService.getId());

        response.setWorkerId(
                workerService.getWorker().getId()
        );

        response.setServiceId(
                workerService.getService().getId()
        );

        response.setPrice(workerService.getPrice());
        response.setCreatedAt(workerService.getCreatedAt());
        response.setUpdatedAt(workerService.getUpdatedAt());

        return response;
    }
}