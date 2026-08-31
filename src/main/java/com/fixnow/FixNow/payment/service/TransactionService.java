package com.fixnow.FixNow.payment.service;

import com.fixnow.FixNow.payment.dto.TransactionCreateRequest;
import com.fixnow.FixNow.payment.dto.TransactionResponse;

import java.util.List;

public interface TransactionService {

    TransactionResponse createTransaction(
            TransactionCreateRequest request
    );

    TransactionResponse getTransactionById(Long id);

    List<TransactionResponse> getTransactionsByPaymentId(
            Long paymentId
    );

    TransactionResponse getTransactionByGatewayId(
            String gatewayTransactionId
    );

    void deleteTransaction(Long id);
}