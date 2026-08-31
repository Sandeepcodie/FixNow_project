package com.fixnow.FixNow.customerrequest.repository;

import com.fixnow.FixNow.customerrequest.dto.DiagnosisResponse;
import com.fixnow.FixNow.customerrequest.entity.Diagnosis;

public class DiagnosisMapper {

    private DiagnosisMapper() {
    }

    public static DiagnosisResponse toResponse(
            Diagnosis diagnosis) {

        DiagnosisResponse response =
                new DiagnosisResponse();

        response.setId(
                diagnosis.getId()
        );

        if (diagnosis.getServiceRequest() != null) {
            response.setServiceRequestId(
                    diagnosis.getServiceRequest().getId()
            );
        }

        response.setProblemType(
                diagnosis.getProblemType()
        );

        response.setDescription(
                diagnosis.getDescription()
        );

        response.setEstimatedCost(
                diagnosis.getEstimatedCost()
        );

        response.setEstimatedDuration(
                diagnosis.getEstimatedDuration()
        );

        response.setConfidenceScore(
                diagnosis.getConfidenceScore()
        );

        response.setCreatedAt(
                diagnosis.getCreatedAt()
        );

        return response;
    }
}