package com.fixnow.FixNow.service.controller;

import com.fixnow.FixNow.service.dto.ServiceCreateRequest;
import com.fixnow.FixNow.service.dto.ServiceResponse;
import com.fixnow.FixNow.service.dto.ServiceUpdateRequest;
import com.fixnow.FixNow.service.service.ServiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/services")
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @PostMapping
    public ResponseEntity<ServiceResponse> createService(
            @Valid @RequestBody ServiceCreateRequest request) {

        ServiceResponse response = serviceService.createService(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponse> getServiceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                serviceService.getServiceById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<ServiceResponse>> getAllServices() {

        return ResponseEntity.ok(
                serviceService.getAllServices()
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ServiceResponse> updateService(
            @PathVariable Long id,
            @Valid @RequestBody ServiceUpdateRequest request) {

        return ResponseEntity.ok(
                serviceService.updateService(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivateService(
            @PathVariable Long id) {

        serviceService.deactivateService(id);

        return ResponseEntity.noContent().build();
    }
}