package com.fixnow.FixNow.payment.controller;

import com.fixnow.FixNow.payment.dto.TransactionCreateRequest;
import com.fixnow.FixNow.payment.dto.TransactionResponse;
import com.fixnow.FixNow.payment.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @RequestBody TransactionCreateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        transactionService.createTransaction(request)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                transactionService.getTransactionById(id)
        );
    }

    @GetMapping("/payment/{paymentId}")
    public ResponseEntity<List<TransactionResponse>>
    getTransactionsByPaymentId(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                transactionService
                        .getTransactionsByPaymentId(paymentId)
        );
    }

    @GetMapping("/gateway/{gatewayTransactionId}")
    public ResponseEntity<TransactionResponse>
    getTransactionByGatewayId(
            @PathVariable String gatewayTransactionId) {

        return ResponseEntity.ok(
                transactionService
                        .getTransactionByGatewayId(
                                gatewayTransactionId
                        )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Long id) {

        transactionService.deleteTransaction(id);

        return ResponseEntity.noContent().build();
    }
}