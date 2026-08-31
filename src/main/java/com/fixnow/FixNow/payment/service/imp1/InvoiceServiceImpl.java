package com.fixnow.FixNow.payment.service.imp1;

import com.fixnow.FixNow.payment.dto.InvoiceCreateRequest;
import com.fixnow.FixNow.payment.dto.InvoiceResponse;
import com.fixnow.FixNow.payment.entity.Invoice;
import com.fixnow.FixNow.payment.entity.Payment;
import com.fixnow.FixNow.payment.mapper.InvoiceMapper;
import com.fixnow.FixNow.payment.repository.InvoiceRepository;
import com.fixnow.FixNow.payment.repository.PaymentRepository;
import com.fixnow.FixNow.payment.service.InvoiceService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;

    public InvoiceServiceImpl(
            InvoiceRepository invoiceRepository,
            PaymentRepository paymentRepository
    ) {
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public InvoiceResponse createInvoice(
            InvoiceCreateRequest request) {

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

        // 2. Check whether invoice already exists
        if (invoiceRepository
                .findByPaymentId(request.getPaymentId())
                .isPresent()) {

            throw new RuntimeException(
                    "Invoice already exists for payment id: "
                            + request.getPaymentId()
            );
        }
        if (!"SUCCESS".equals(payment.getPaymentStatus())) {

            throw new RuntimeException(
                    "Invoice can only be created for a successful payment"
            );
        }

        // 3. Create invoice
        Invoice invoice = new Invoice();

        invoice.setPayment(payment);

        // 4. Generate invoice number
        invoice.setInvoiceNumber(
                "INV-" + System.currentTimeMillis()
        );

        // 5. Initially URL can be null
        invoice.setInvoiceUrl(null);

        // 6. Issue time
        invoice.setIssuedAt(
                LocalDateTime.now()
        );

        // 7. Save
        Invoice saved =
                invoiceRepository.save(invoice);

        // 8. Entity → Response
        return InvoiceMapper.toResponse(saved);
    }

    @Override
    public InvoiceResponse getInvoiceById(Long id) {

        Invoice invoice =
                invoiceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invoice not found with id: "
                                                + id
                                )
                        );

        return InvoiceMapper.toResponse(invoice);
    }

    @Override
    public InvoiceResponse getInvoiceByPaymentId(
            Long paymentId) {

        Invoice invoice =
                invoiceRepository.findByPaymentId(paymentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invoice not found for payment id: "
                                                + paymentId
                                )
                        );

        return InvoiceMapper.toResponse(invoice);
    }

    @Override
    public void deleteInvoice(Long id) {

        Invoice invoice =
                invoiceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invoice not found with id: "
                                                + id
                                )
                        );

        invoiceRepository.delete(invoice);
    }
}