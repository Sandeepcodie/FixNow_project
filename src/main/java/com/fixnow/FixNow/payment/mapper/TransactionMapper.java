package com.fixnow.FixNow.payment.mapper;

import com.fixnow.FixNow.payment.dto.TransactionResponse;
import com.fixnow.FixNow.payment.entity.Transaction;

public class TransactionMapper {

    private TransactionMapper() {
    }

    public static TransactionResponse toResponse(
            Transaction transaction) {

        TransactionResponse response =
                new TransactionResponse();

        response.setId(
                transaction.getId()
        );

        response.setPaymentId(
                transaction.getPayment().getId()
        );

        response.setGatewayTransactionId(
                transaction.getGatewayTransactionId()
        );

        response.setGatewayName(
                transaction.getGatewayName()
        );

        response.setTransactionStatus(
                transaction.getTransactionStatus()
        );

        response.setTransactionAmount(
                transaction.getTransactionAmount()
        );

        response.setTransactionTime(
                transaction.getTransactionTime()
        );

        return response;
    }
}