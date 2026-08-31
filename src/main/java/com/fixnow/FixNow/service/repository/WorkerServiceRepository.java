package com.fixnow.FixNow.service.repository;

import com.fixnow.FixNow.service.entity.WorkerService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkerServiceRepository
        extends JpaRepository<WorkerService, Long> {

    boolean existsByWorkerIdAndServiceId(
            Long workerId,
            Long serviceId
    );

    List<WorkerService> findByWorkerId(Long workerId);
}