package com.fixnow.FixNow.payment.dto;

public class InvoiceCreateRequest {

    private Long paymentId;

    public InvoiceCreateRequest() {
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }
}