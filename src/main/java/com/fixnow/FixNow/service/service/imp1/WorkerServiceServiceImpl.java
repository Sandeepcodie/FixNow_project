package com.fixnow.FixNow.service.service.imp1;

import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import com.fixnow.FixNow.Identity.repository.WorkerProfileRepository;
import com.fixnow.FixNow.service.dto.WorkerServiceCreateRequest;
import com.fixnow.FixNow.service.dto.WorkerServiceResponse;
import com.fixnow.FixNow.service.dto.WorkerServiceUpdateRequest;
import com.fixnow.FixNow.service.entity.Service;
import com.fixnow.FixNow.service.entity.WorkerService;
import com.fixnow.FixNow.service.mapper.WorkerServiceMapper;
import com.fixnow.FixNow.service.repository.ServiceRepository;
import com.fixnow.FixNow.service.repository.WorkerServiceRepository;
import com.fixnow.FixNow.service.service.WorkerServiceService;


import java.util.List;


@org.springframework.stereotype.Service
public class WorkerServiceServiceImpl
        implements WorkerServiceService {

    private final WorkerServiceRepository workerServiceRepository;
    private final WorkerProfileRepository workerProfileRepository;
    private final ServiceRepository serviceRepository;

    public WorkerServiceServiceImpl(
            WorkerServiceRepository workerServiceRepository,
            WorkerProfileRepository workerProfileRepository,
            ServiceRepository serviceRepository
    ) {
        this.workerServiceRepository = workerServiceRepository;
        this.workerProfileRepository = workerProfileRepository;
        this.serviceRepository = serviceRepository;
    }

    @Override
    public WorkerServiceResponse createWorkerService(
            WorkerServiceCreateRequest request
    ) {

        WorkerProfile worker =
                workerProfileRepository.findById(request.getWorkerId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Worker not found with id: "
                                                + request.getWorkerId()
                                )
                        );

        Service service =
                serviceRepository.findById(request.getServiceId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service not found with id: "
                                                + request.getServiceId()
                                )
                        );

        if (workerServiceRepository
                .existsByWorkerIdAndServiceId(
                        request.getWorkerId(),
                        request.getServiceId()
                )) {

            throw new RuntimeException(
                    "Worker already provides this service"
            );
        }

        WorkerService workerService =
                WorkerServiceMapper.toEntity(request);

        workerService.setWorker(worker);
        workerService.setService(service);

        WorkerService savedWorkerService =
                workerServiceRepository.save(workerService);

        return WorkerServiceMapper.toResponse(
                savedWorkerService
        );
    }

    @Override
    public WorkerServiceResponse getWorkerServiceById(
            Long id
    ) {

        WorkerService workerService =
                workerServiceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Worker service not found with id: "
                                                + id
                                )
                        );

        return WorkerServiceMapper.toResponse(workerService);
    }

    @Override
    public List<WorkerServiceResponse> getWorkerServicesByWorkerId(
            Long workerId
    ) {

        if (!workerProfileRepository.existsById(workerId)) {
            throw new RuntimeException(
                    "Worker not found with id: " + workerId
            );
        }

        return workerServiceRepository
                .findByWorkerId(workerId)
                .stream()
                .map(WorkerServiceMapper::toResponse)
                .toList();
    }

    @Override
    public WorkerServiceResponse updateWorkerService(
            Long id,
            WorkerServiceUpdateRequest request
    ) {

        WorkerService workerService =
                workerServiceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Worker service not found with id: "
                                                + id
                                )
                        );

        WorkerServiceMapper.updateEntity(
                workerService,
                request
        );

        WorkerService updatedWorkerService =
                workerServiceRepository.save(workerService);

        return WorkerServiceMapper.toResponse(
                updatedWorkerService
        );
    }

    @Override
    public void deleteWorkerService(Long id) {

        WorkerService workerService =
                workerServiceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Worker service not found with id: "
                                                + id
                                )
                        );

        workerServiceRepository.delete(workerService);
    }
}