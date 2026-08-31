package com.fixnow.FixNow.payment.mapper;

import com.fixnow.FixNow.payment.dto.InvoiceResponse;
import com.fixnow.FixNow.payment.entity.Invoice;

public class InvoiceMapper {

    private InvoiceMapper() {
    }

    public static InvoiceResponse toResponse(
            Invoice invoice) {

        InvoiceResponse response =
                new InvoiceResponse();

        response.setId(
                invoice.getId()
        );

        response.setPaymentId(
                invoice.getPayment().getId()
        );

        response.setInvoiceNumber(
                invoice.getInvoiceNumber()
        );

        response.setInvoiceUrl(
                invoice.getInvoiceUrl()
        );

        response.setIssuedAt(
                invoice.getIssuedAt()
        );

        return response;
    }
}