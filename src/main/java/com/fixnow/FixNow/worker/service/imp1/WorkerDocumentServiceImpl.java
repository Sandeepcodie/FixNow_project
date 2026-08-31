package com.fixnow.FixNow.worker.service.imp1;

import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import com.fixnow.FixNow.Identity.repository.WorkerProfileRepository;
import com.fixnow.FixNow.worker.dto.WorkerDocumentCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerDocumentResponse;
import com.fixnow.FixNow.worker.dto.WorkerDocumentUpdateRequest;
import com.fixnow.FixNow.worker.entity.WorkerDocument;
import com.fixnow.FixNow.worker.mapper.WorkerDocumentMapper;
import com.fixnow.FixNow.worker.repository.WorkerDocumentRepository;
import com.fixnow.FixNow.worker.service.WorkerDocumentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WorkerDocumentServiceImpl
        implements WorkerDocumentService {

    private final WorkerDocumentRepository documentRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public WorkerDocumentServiceImpl(
            WorkerDocumentRepository documentRepository,
            WorkerProfileRepository workerProfileRepository
    ) {
        this.documentRepository = documentRepository;
        this.workerProfileRepository = workerProfileRepository;
    }

    @Override
    public WorkerDocumentResponse createDocument(
            WorkerDocumentCreateRequest request) {

        WorkerProfile worker =
                workerProfileRepository.findById(
                        request.getWorkerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Worker not found with id: "
                                        + request.getWorkerId()
                        )
                );

        WorkerDocument document =
                new WorkerDocument();

        document.setWorker(worker);

        document.setDocumentType(
                request.getDocumentType()
        );

        document.setDocumentUrl(
                request.getDocumentUrl()
        );

        // New document always starts as PENDING
        document.setVerificationStatus("PENDING");

        document.setCreatedAt(
                LocalDateTime.now()
        );

        document.setUpdatedAt(
                LocalDateTime.now()
        );

        WorkerDocument saved =
                documentRepository.save(document);

        return WorkerDocumentMapper.toResponse(saved);
    }

    @Override
    public WorkerDocumentResponse getDocumentById(
            Long id) {

        WorkerDocument document =
                documentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Document not found with id: "
                                                + id
                                )
                        );

        return WorkerDocumentMapper.toResponse(document);
    }

    @Override
    public List<WorkerDocumentResponse> getWorkerDocuments(
            Long workerId) {

        return documentRepository
                .findByWorkerId(workerId)
                .stream()
                .map(WorkerDocumentMapper::toResponse)
                .toList();
    }

    @Override
    public WorkerDocumentResponse updateDocument(
            Long id,
            WorkerDocumentUpdateRequest request) {

        WorkerDocument document =
                documentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Document not found with id: "
                                                + id
                                )
                        );

        if (request.getDocumentType() != null) {
            document.setDocumentType(
                    request.getDocumentType()
            );
        }

        if (request.getDocumentUrl() != null) {
            document.setDocumentUrl(
                    request.getDocumentUrl()
            );
        }

        if (request.getVerificationStatus() != null) {
            document.setVerificationStatus(
                    request.getVerificationStatus()
            );
        }

        document.setUpdatedAt(
                LocalDateTime.now()
        );

        WorkerDocument updated =
                documentRepository.save(document);

        return WorkerDocumentMapper.toResponse(updated);
    }

    @Override
    public void deleteDocument(Long id) {

        WorkerDocument document =
                documentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Document not found with id: "
                                                + id
                                )
                        );

        documentRepository.delete(document);
    }
}