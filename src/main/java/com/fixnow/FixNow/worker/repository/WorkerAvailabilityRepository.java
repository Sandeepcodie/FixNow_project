package com.fixnow.FixNow.worker.repository;

import com.fixnow.FixNow.worker.entity.WorkerAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkerAvailabilityRepository
        extends JpaRepository<WorkerAvailability, Long> {

    List<WorkerAvailability> findByWorkerId(Long workerId);
}