package com.fixnow.FixNow.payment.service;

import com.fixnow.FixNow.payment.dto.InvoiceCreateRequest;
import com.fixnow.FixNow.payment.dto.InvoiceResponse;

public interface InvoiceService {

    InvoiceResponse createInvoice(
            InvoiceCreateRequest request
    );

    InvoiceResponse getInvoiceById(Long id);

    InvoiceResponse getInvoiceByPaymentId(Long paymentId);

    void deleteInvoice(Long id);
}