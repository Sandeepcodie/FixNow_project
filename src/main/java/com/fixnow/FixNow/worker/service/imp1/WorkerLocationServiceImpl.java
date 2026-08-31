package com.fixnow.FixNow.worker.service.imp1;

import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import com.fixnow.FixNow.Identity.repository.WorkerProfileRepository;
import com.fixnow.FixNow.worker.dto.WorkerLocationCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerLocationResponse;
import com.fixnow.FixNow.worker.dto.WorkerLocationUpdateRequest;
import com.fixnow.FixNow.worker.entity.WorkerLocation;
import com.fixnow.FixNow.worker.mapper.WorkerLocationMapper;
import com.fixnow.FixNow.worker.repository.WorkerLocationRepository;
import com.fixnow.FixNow.worker.service.WorkerLocationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class WorkerLocationServiceImpl
        implements WorkerLocationService {

    private final WorkerLocationRepository locationRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public WorkerLocationServiceImpl(
            WorkerLocationRepository locationRepository,
            WorkerProfileRepository workerProfileRepository
    ) {
        this.locationRepository = locationRepository;
        this.workerProfileRepository = workerProfileRepository;
    }

    @Override
    public WorkerLocationResponse createLocation(
            WorkerLocationCreateRequest request) {

        WorkerProfile worker =
                workerProfileRepository.findById(
                        request.getWorkerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Worker not found with id: "
                                        + request.getWorkerId()
                        )
                );

        WorkerLocation location =
                locationRepository
                        .findByWorkerId(request.getWorkerId())
                        .orElseGet(WorkerLocation::new);

        location.setWorker(worker);

        location.setLatitude(
                request.getLatitude()
        );

        location.setLongitude(
                request.getLongitude()
        );

        location.setUpdatedAt(
                LocalDateTime.now()
        );

        WorkerLocation saved =
                locationRepository.save(location);

        return WorkerLocationMapper.toResponse(saved);
    }

    @Override
    public WorkerLocationResponse getWorkerLocation(
            Long workerId) {

        WorkerLocation location =
                locationRepository.findByWorkerId(workerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Location not found for worker id: "
                                                + workerId
                                )
                        );

        return WorkerLocationMapper.toResponse(location);
    }

    @Override
    public WorkerLocationResponse updateLocation(
            Long workerId,
            WorkerLocationUpdateRequest request) {

        WorkerLocation location =
                locationRepository.findByWorkerId(workerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Location not found for worker id: "
                                                + workerId
                                )
                        );

        location.setLatitude(
                request.getLatitude()
        );

        location.setLongitude(
                request.getLongitude()
        );

        location.setUpdatedAt(
                LocalDateTime.now()
        );

        WorkerLocation updated =
                locationRepository.save(location);

        return WorkerLocationMapper.toResponse(updated);
    }
}