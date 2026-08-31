package com.fixnow.FixNow.worker.service;

import com.fixnow.FixNow.worker.dto.WorkerDocumentCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerDocumentResponse;
import com.fixnow.FixNow.worker.dto.WorkerDocumentUpdateRequest;

import java.util.List;

public interface WorkerDocumentService {

    WorkerDocumentResponse createDocument(
            WorkerDocumentCreateRequest request
    );

    WorkerDocumentResponse getDocumentById(Long id);

    List<WorkerDocumentResponse> getWorkerDocuments(Long workerId);

    WorkerDocumentResponse updateDocument(
            Long id,
            WorkerDocumentUpdateRequest request
    );

    void deleteDocument(Long id);
}