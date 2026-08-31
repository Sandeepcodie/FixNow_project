package com.fixnow.FixNow.payment.repository;

import com.fixnow.FixNow.payment.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findByPaymentId(Long paymentId);

    Optional<Transaction> findByGatewayTransactionId(
            String gatewayTransactionId
    );
}