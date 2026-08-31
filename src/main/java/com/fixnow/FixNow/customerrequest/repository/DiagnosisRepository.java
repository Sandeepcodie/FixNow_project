package com.fixnow.FixNow.customerrequest.repository;

import com.fixnow.FixNow.customerrequest.entity.Diagnosis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DiagnosisRepository
        extends JpaRepository<Diagnosis, Long> {

    List<Diagnosis> findByServiceRequestId(Long serviceRequestId);
}