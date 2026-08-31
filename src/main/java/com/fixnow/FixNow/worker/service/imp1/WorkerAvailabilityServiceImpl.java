package com.fixnow.FixNow.worker.service.imp1;

import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import com.fixnow.FixNow.Identity.repository.WorkerProfileRepository;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityResponse;
import com.fixnow.FixNow.worker.dto.WorkerAvailabilityUpdateRequest;
import com.fixnow.FixNow.worker.entity.WorkerAvailability;
import com.fixnow.FixNow.worker.mapper.WorkerAvailabilityMapper;
import com.fixnow.FixNow.worker.repository.WorkerAvailabilityRepository;
import com.fixnow.FixNow.worker.service.WorkerAvailabilityService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WorkerAvailabilityServiceImpl
        implements WorkerAvailabilityService {

    private final WorkerAvailabilityRepository availabilityRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public WorkerAvailabilityServiceImpl(
            WorkerAvailabilityRepository availabilityRepository,
            WorkerProfileRepository workerProfileRepository
    ) {
        this.availabilityRepository = availabilityRepository;
        this.workerProfileRepository = workerProfileRepository;
    }

    @Override
    public WorkerAvailabilityResponse createAvailability(
            WorkerAvailabilityCreateRequest request) {

        WorkerProfile worker =
                workerProfileRepository.findById(
                        request.getWorkerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Worker not found with id: "
                                        + request.getWorkerId()
                        )
                );

        WorkerAvailability availability =
                new WorkerAvailability();

        availability.setWorker(worker);

        availability.setDayOfWeek(
                request.getDayOfWeek()
        );

        availability.setStartTime(
                request.getStartTime()
        );

        availability.setEndTime(
                request.getEndTime()
        );

        availability.setAvailable(
                request.getAvailable()
        );

        availability.setCreatedAt(
                LocalDateTime.now()
        );

        availability.setUpdatedAt(
                LocalDateTime.now()
        );

        WorkerAvailability saved =
                availabilityRepository.save(
                        availability
                );

        return WorkerAvailabilityMapper.toResponse(saved);
    }

    @Override
    public WorkerAvailabilityResponse getAvailabilityById(
            Long id) {

        WorkerAvailability availability =
                availabilityRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Availability not found with id: "
                                                + id
                                )
                        );

        return WorkerAvailabilityMapper.toResponse(
                availability
        );
    }

    @Override
    public List<WorkerAvailabilityResponse>
    getAllAvailability() {

        return availabilityRepository.findAll()
                .stream()
                .map(WorkerAvailabilityMapper::toResponse)
                .toList();
    }

    @Override
    public List<WorkerAvailabilityResponse>
    getWorkerAvailability(Long workerId) {

        return availabilityRepository
                .findByWorkerId(workerId)
                .stream()
                .map(WorkerAvailabilityMapper::toResponse)
                .toList();
    }

    @Override
    public WorkerAvailabilityResponse updateAvailability(
            Long id,
            WorkerAvailabilityUpdateRequest request) {

        WorkerAvailability availability =
                availabilityRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Availability not found with id: "
                                                + id
                                )
                        );

        if (request.getDayOfWeek() != null) {
            availability.setDayOfWeek(
                    request.getDayOfWeek()
            );
        }

        if (request.getStartTime() != null) {
            availability.setStartTime(
                    request.getStartTime()
            );
        }

        if (request.getEndTime() != null) {
            availability.setEndTime(
                    request.getEndTime()
            );
        }

        if (request.getAvailable() != null) {
            availability.setAvailable(
                    request.getAvailable()
            );
        }

        availability.setUpdatedAt(
                LocalDateTime.now()
        );

        WorkerAvailability updated =
                availabilityRepository.save(
                        availability
                );

        return WorkerAvailabilityMapper.toResponse(
                updated
        );
    }

    @Override
    public void deleteAvailability(Long id) {

        WorkerAvailability availability =
                availabilityRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Availability not found with id: "
                                                + id
                                )
                        );

        availabilityRepository.delete(availability);
    }
}