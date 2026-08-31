package com.fixnow.FixNow.worker.controller;

import com.fixnow.FixNow.worker.dto.WorkerDocumentCreateRequest;
import com.fixnow.FixNow.worker.dto.WorkerDocumentResponse;
import com.fixnow.FixNow.worker.dto.WorkerDocumentUpdateRequest;
import com.fixnow.FixNow.worker.service.WorkerDocumentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/worker-documents")
public class WorkerDocumentController {

    private final WorkerDocumentService documentService;

    public WorkerDocumentController(
            WorkerDocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    public ResponseEntity<WorkerDocumentResponse> createDocument(
            @RequestBody WorkerDocumentCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(documentService.createDocument(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkerDocumentResponse> getDocumentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                documentService.getDocumentById(id)
        );
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<WorkerDocumentResponse>>
    getWorkerDocuments(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                documentService.getWorkerDocuments(workerId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkerDocumentResponse> updateDocument(
            @PathVariable Long id,
            @RequestBody WorkerDocumentUpdateRequest request) {

        return ResponseEntity.ok(
                documentService.updateDocument(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(
            @PathVariable Long id) {

        documentService.deleteDocument(id);

        return ResponseEntity.noContent().build();
    }
}