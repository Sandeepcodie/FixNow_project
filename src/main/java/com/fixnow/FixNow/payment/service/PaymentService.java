package com.fixnow.FixNow.payment.service;

import com.fixnow.FixNow.payment.dto.PaymentCreateRequest;
import com.fixnow.FixNow.payment.dto.PaymentResponse;

import java.util.List;

public interface PaymentService {

    PaymentResponse createPayment(
            PaymentCreateRequest request
    );

    PaymentResponse getPaymentById(Long id);

    List<PaymentResponse> getPaymentsByBookingId(
            Long bookingId
    );

    PaymentResponse getLatestPaymentByBookingId(
            Long bookingId
    );

    PaymentResponse updatePaymentStatus(
            Long id,
            String status
    );
}