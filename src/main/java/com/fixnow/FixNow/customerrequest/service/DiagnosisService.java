package com.fixnow.FixNow.customerrequest.service;

import com.fixnow.FixNow.customerrequest.dto.DiagnosisCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.DiagnosisResponse;

import java.util.List;

public interface DiagnosisService {

    DiagnosisResponse createDiagnosis(
            DiagnosisCreateRequest request
    );

    DiagnosisResponse getDiagnosisById(Long id);

    List<DiagnosisResponse> getDiagnosesByServiceRequestId(
            Long serviceRequestId
    );

    void deleteDiagnosis(Long id);
}