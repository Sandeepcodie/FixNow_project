package com.fixnow.FixNow.customerrequest.controller;

import com.fixnow.FixNow.customerrequest.dto.ServiceRequestCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestResponse;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestUpdateRequest;
import com.fixnow.FixNow.customerrequest.service.ServiceRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/service-requests")
public class ServiceRequestController {

    private final ServiceRequestService serviceRequestService;

    public ServiceRequestController(
            ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }

    @PostMapping
    public ResponseEntity<ServiceRequestResponse> createServiceRequest(
            @Valid @RequestBody ServiceRequestCreateRequest request) {

        ServiceRequestResponse response =
                serviceRequestService.createServiceRequest(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequestResponse> getServiceRequestById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                serviceRequestService.getServiceRequestById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<ServiceRequestResponse>>
    getAllServiceRequests() {

        return ResponseEntity.ok(
                serviceRequestService.getAllServiceRequests()
        );
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ServiceRequestResponse>>
    getCustomerServiceRequests(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                serviceRequestService
                        .getCustomerServiceRequests(customerId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceRequestResponse> updateServiceRequest(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequestUpdateRequest request) {

        return ResponseEntity.ok(
                serviceRequestService
                        .updateServiceRequest(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelServiceRequest(
            @PathVariable Long id) {

        serviceRequestService.cancelServiceRequest(id);

        return ResponseEntity.noContent().build();
    }
}