package com.fixnow.FixNow.payment.service.imp1;

import com.fixnow.FixNow.booking.entity.Booking;
import com.fixnow.FixNow.booking.repository.BookingRepository;
import com.fixnow.FixNow.payment.dto.PaymentCreateRequest;
import com.fixnow.FixNow.payment.dto.PaymentResponse;
import com.fixnow.FixNow.payment.entity.Payment;
import com.fixnow.FixNow.payment.mapper.PaymentMapper;
import com.fixnow.FixNow.payment.repository.PaymentRepository;
import com.fixnow.FixNow.payment.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            BookingRepository bookingRepository
    ) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public PaymentResponse createPayment(
            PaymentCreateRequest request) {

        // 1. Find booking
        Booking booking =
                bookingRepository.findById(
                        request.getBookingId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with id: "
                                        + request.getBookingId()
                        )
                );

        // 2. Create payment
        Payment payment = new Payment();

        payment.setBooking(booking);

        payment.setAmount(
                request.getAmount()
        );

        payment.setPaymentMethod(
                request.getPaymentMethod()
        );

        // Payment initially pending
        payment.setPaymentStatus("PENDING");

        payment.setPaidAt(null);

        LocalDateTime now = LocalDateTime.now();

        payment.setCreatedAt(now);
        payment.setUpdatedAt(now);

        // 3. Save
        Payment saved =
                paymentRepository.save(payment);

        // 4. Entity → Response
        return PaymentMapper.toResponse(saved);
    }

    @Override
    public PaymentResponse getPaymentById(Long id) {

        Payment payment =
                paymentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Payment not found with id: "
                                                + id
                                )
                        );

        return PaymentMapper.toResponse(payment);
    }

    @Override
    public List<PaymentResponse> getPaymentsByBookingId(
            Long bookingId) {

        return paymentRepository
                .findByBookingId(bookingId)
                .stream()
                .map(PaymentMapper::toResponse)
                .toList();
    }

    @Override
    public PaymentResponse getLatestPaymentByBookingId(
            Long bookingId) {

        Payment payment =
                paymentRepository
                        .findFirstByBookingIdOrderByCreatedAtDesc(
                                bookingId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Payment not found for booking id: "
                                                + bookingId
                                )
                        );

        return PaymentMapper.toResponse(payment);
    }

    @Override
    public PaymentResponse updatePaymentStatus(
            Long id,
            String status) {

        Payment payment =
                paymentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Payment not found with id: "
                                                + id
                                )
                        );

        payment.setPaymentStatus(status);

        if ("SUCCESS".equals(status)) {
            payment.setPaidAt(
                    LocalDateTime.now()
            );
        }

        payment.setUpdatedAt(
                LocalDateTime.now()
        );

        Payment updated =
                paymentRepository.save(payment);

        return PaymentMapper.toResponse(updated);
    }
}