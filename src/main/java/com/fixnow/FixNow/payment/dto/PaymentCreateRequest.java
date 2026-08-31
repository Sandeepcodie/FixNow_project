package com.fixnow.FixNow.payment.dto;

import java.math.BigDecimal;

public class PaymentCreateRequest {

    private Long bookingId;
    private BigDecimal amount;
    private String paymentMethod;

    public PaymentCreateRequest() {
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}