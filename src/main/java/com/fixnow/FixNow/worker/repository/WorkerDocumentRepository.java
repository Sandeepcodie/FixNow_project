package com.fixnow.FixNow.worker.repository;

import com.fixnow.FixNow.worker.entity.WorkerDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkerDocumentRepository
        extends JpaRepository<WorkerDocument, Long> {

    List<WorkerDocument> findByWorkerId(Long workerId);
}