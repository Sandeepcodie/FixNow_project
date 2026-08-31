package com.fixnow.FixNow.customerrequest.controller;

import com.fixnow.FixNow.customerrequest.dto.AttachmentCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.AttachmentResponse;
import com.fixnow.FixNow.customerrequest.service.AttachmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attachments")
public class AttachmentController {

    private final AttachmentService attachmentService;

    public AttachmentController(
            AttachmentService attachmentService) {
        this.attachmentService = attachmentService;
    }

    @PostMapping
    public ResponseEntity<AttachmentResponse> createAttachment(
            @RequestBody AttachmentCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        attachmentService.createAttachment(request)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttachmentResponse> getAttachmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                attachmentService.getAttachmentById(id)
        );
    }

    @GetMapping("/service-request/{serviceRequestId}")
    public ResponseEntity<List<AttachmentResponse>>
    getAttachmentsByServiceRequestId(
            @PathVariable Long serviceRequestId) {

        return ResponseEntity.ok(
                attachmentService
                        .getAttachmentsByServiceRequestId(
                                serviceRequestId
                        )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttachment(
            @PathVariable Long id) {

        attachmentService.deleteAttachment(id);

        return ResponseEntity.noContent().build();
    }
}