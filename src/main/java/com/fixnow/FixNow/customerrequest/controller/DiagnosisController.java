package com.fixnow.FixNow.customerrequest.controller;

import com.fixnow.FixNow.customerrequest.dto.DiagnosisCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.DiagnosisResponse;
import com.fixnow.FixNow.customerrequest.service.DiagnosisService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/diagnoses")
public class DiagnosisController {

    private final DiagnosisService diagnosisService;

    public DiagnosisController(
            DiagnosisService diagnosisService) {
        this.diagnosisService = diagnosisService;
    }

    @PostMapping
    public ResponseEntity<DiagnosisResponse> createDiagnosis(
            @RequestBody DiagnosisCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        diagnosisService.createDiagnosis(request)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiagnosisResponse> getDiagnosisById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                diagnosisService.getDiagnosisById(id)
        );
    }

    @GetMapping("/service-request/{serviceRequestId}")
    public ResponseEntity<List<DiagnosisResponse>>
    getDiagnosesByServiceRequestId(
            @PathVariable Long serviceRequestId) {

        return ResponseEntity.ok(
                diagnosisService
                        .getDiagnosesByServiceRequestId(
                                serviceRequestId
                        )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiagnosis(
            @PathVariable Long id) {

        diagnosisService.deleteDiagnosis(id);

        return ResponseEntity.noContent().build();
    }
}