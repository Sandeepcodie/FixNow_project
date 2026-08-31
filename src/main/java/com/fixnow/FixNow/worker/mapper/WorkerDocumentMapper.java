package com.fixnow.FixNow.worker.mapper;

import com.fixnow.FixNow.worker.dto.WorkerDocumentResponse;
import com.fixnow.FixNow.worker.entity.WorkerDocument;

public class WorkerDocumentMapper {

    private WorkerDocumentMapper() {
    }

    public static WorkerDocumentResponse toResponse(
            WorkerDocument document) {

        WorkerDocumentResponse response =
                new WorkerDocumentResponse();

        response.setId(document.getId());

        response.setWorkerId(
                document.getWorker().getId()
        );

        response.setDocumentType(
                document.getDocumentType()
        );

        response.setDocumentUrl(
                document.getDocumentUrl()
        );

        response.setVerificationStatus(
                document.getVerificationStatus()
        );

        response.setCreatedAt(
                document.getCreatedAt()
        );

        response.setUpdatedAt(
                document.getUpdatedAt()
        );

        return response;
    }
}