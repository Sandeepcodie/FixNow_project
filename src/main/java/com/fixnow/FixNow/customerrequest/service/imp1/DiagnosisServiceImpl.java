package com.fixnow.FixNow.customerrequest.service.imp1;

import com.fixnow.FixNow.customerrequest.dto.DiagnosisCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.DiagnosisResponse;
import com.fixnow.FixNow.customerrequest.entity.Diagnosis;
import com.fixnow.FixNow.customerrequest.entity.ServiceRequest;
import com.fixnow.FixNow.customerrequest.mapper.DiagnosisMapper;
import com.fixnow.FixNow.customerrequest.repository.DiagnosisRepository;
import com.fixnow.FixNow.customerrequest.repository.ServiceRequestRepository;
import com.fixnow.FixNow.customerrequest.service.DiagnosisService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DiagnosisServiceImpl
        implements DiagnosisService {

    private final DiagnosisRepository diagnosisRepository;
    private final ServiceRequestRepository serviceRequestRepository;

    public DiagnosisServiceImpl(
            DiagnosisRepository diagnosisRepository,
            ServiceRequestRepository serviceRequestRepository
    ) {
        this.diagnosisRepository = diagnosisRepository;
        this.serviceRequestRepository = serviceRequestRepository;
    }

    @Override
    public DiagnosisResponse createDiagnosis(
            DiagnosisCreateRequest request) {

        ServiceRequest serviceRequest =
                serviceRequestRepository.findById(
                        request.getServiceRequestId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Service request not found with id: "
                                        + request.getServiceRequestId()
                        )
                );

        Diagnosis diagnosis = new Diagnosis();

        diagnosis.setServiceRequest(serviceRequest);

        diagnosis.setProblemType(
                request.getProblemType()
        );

        diagnosis.setDescription(
                request.getDescription()
        );

        diagnosis.setEstimatedCost(
                request.getEstimatedCost()
        );

        diagnosis.setEstimatedDuration(
                request.getEstimatedDuration()
        );

        diagnosis.setConfidenceScore(
                request.getConfidenceScore()
        );

        diagnosis.setCreatedAt(
                LocalDateTime.now()
        );

        Diagnosis saved =
                diagnosisRepository.save(diagnosis);

        return DiagnosisMapper.toResponse(saved);
    }

    @Override
    public DiagnosisResponse getDiagnosisById(Long id) {

        Diagnosis diagnosis =
                diagnosisRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Diagnosis not found with id: "
                                                + id
                                )
                        );

        return DiagnosisMapper.toResponse(diagnosis);
    }

    @Override
    public List<DiagnosisResponse>
    getDiagnosesByServiceRequestId(
            Long serviceRequestId) {

        return diagnosisRepository
                .findByServiceRequestId(serviceRequestId)
                .stream()
                .map(DiagnosisMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteDiagnosis(Long id) {

        Diagnosis diagnosis =
                diagnosisRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Diagnosis not found with id: "
                                                + id
                                )
                        );

        diagnosisRepository.delete(diagnosis);
    }
}