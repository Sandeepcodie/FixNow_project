package com.fixnow.FixNow.Identity.repository;


import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerProfileRepository
        extends JpaRepository<WorkerProfile, Long> {
}