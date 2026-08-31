package com.fixnow.FixNow.payment.service.imp1;

import com.fixnow.FixNow.payment.dto.TransactionCreateRequest;
import com.fixnow.FixNow.payment.dto.TransactionResponse;
import com.fixnow.FixNow.payment.entity.Payment;
import com.fixnow.FixNow.payment.entity.Transaction;
import com.fixnow.FixNow.payment.mapper.TransactionMapper;
import com.fixnow.FixNow.payment.repository.PaymentRepository;
import com.fixnow.FixNow.payment.repository.TransactionRepository;
import com.fixnow.FixNow.payment.service.TransactionService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionServiceImpl
        implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final PaymentRepository paymentRepository;

    public TransactionServiceImpl(
            TransactionRepository transactionRepository,
            PaymentRepository paymentRepository
    ) {
        this.transactionRepository = transactionRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public TransactionResponse createTransaction(
            TransactionCreateRequest request) {

        // 1. Find payment
        Payment payment =
                paymentRepository.findById(
                        request.getPaymentId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Payment not found with id: "
                                        + request.getPaymentId()
                        )
                );

        // 2. Check duplicate gateway transaction
        if (transactionRepository
                .findByGatewayTransactionId(
                        request.getGatewayTransactionId()
                )
                .isPresent()) {

            throw new RuntimeException(
                    "Transaction already exists with gateway transaction id: "
                            + request.getGatewayTransactionId()
            );
        }
        if (request.getTransactionAmount() == null ||
                request.getTransactionAmount().compareTo(BigDecimal.ZERO) <= 0) {

            throw new RuntimeException(
                    "Transaction amount must be greater than zero"
            );
        }
        if (request.getTransactionAmount()
                .compareTo(payment.getAmount()) != 0) {

            throw new RuntimeException(
                    "Transaction amount does not match payment amount"
            );
        }

        // 3. Create transaction
        Transaction transaction =
                new Transaction();

        transaction.setPayment(payment);

        transaction.setGatewayTransactionId(
                request.getGatewayTransactionId()
        );

        transaction.setGatewayName(
                request.getGatewayName()
        );

        transaction.setTransactionStatus(
                request.getTransactionStatus()
        );

        transaction.setTransactionAmount(
                request.getTransactionAmount()
        );

        // 4. Server controls transaction time
        transaction.setTransactionTime(
                LocalDateTime.now()
        );

        // 5. Save
        Transaction saved =
                transactionRepository.save(transaction);

        // 6. Entity → Response
        return TransactionMapper.toResponse(saved);
    }

    @Override
    public TransactionResponse getTransactionById(
            Long id) {

        Transaction transaction =
                transactionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Transaction not found with id: "
                                                + id
                                )
                        );

        return TransactionMapper.toResponse(transaction);
    }

    @Override
    public List<TransactionResponse>
    getTransactionsByPaymentId(
            Long paymentId) {

        return transactionRepository
                .findByPaymentId(paymentId)
                .stream()
                .map(TransactionMapper::toResponse)
                .toList();
    }

    @Override
    public TransactionResponse getTransactionByGatewayId(
            String gatewayTransactionId) {

        Transaction transaction =
                transactionRepository
                        .findByGatewayTransactionId(
                                gatewayTransactionId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Transaction not found with gateway id: "
                                                + gatewayTransactionId
                                )
                        );

        return TransactionMapper.toResponse(transaction);
    }

    @Override
    public void deleteTransaction(Long id) {

        Transaction transaction =
                transactionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Transaction not found with id: "
                                                + id
                                )
                        );

        transactionRepository.delete(transaction);
    }
}