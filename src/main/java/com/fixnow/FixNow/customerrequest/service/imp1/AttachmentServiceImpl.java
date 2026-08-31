package com.fixnow.FixNow.customerrequest.service.imp1;

import com.fixnow.FixNow.customerrequest.dto.AttachmentCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.AttachmentResponse;
import com.fixnow.FixNow.customerrequest.entity.Attachment;
import com.fixnow.FixNow.customerrequest.entity.ServiceRequest;
import com.fixnow.FixNow.customerrequest.mapper.AttachmentMapper;
import com.fixnow.FixNow.customerrequest.repository.AttachmentRepository;
import com.fixnow.FixNow.customerrequest.repository.ServiceRequestRepository;
import com.fixnow.FixNow.customerrequest.service.AttachmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttachmentServiceImpl
        implements AttachmentService {

    private final AttachmentRepository attachmentRepository;
    private final ServiceRequestRepository serviceRequestRepository;

    public AttachmentServiceImpl(
            AttachmentRepository attachmentRepository,
            ServiceRequestRepository serviceRequestRepository
    ) {
        this.attachmentRepository = attachmentRepository;
        this.serviceRequestRepository = serviceRequestRepository;
    }

    @Override
    public AttachmentResponse createAttachment(
            AttachmentCreateRequest request) {

        ServiceRequest serviceRequest =
                serviceRequestRepository.findById(
                        request.getServiceRequestId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Service request not found with id: "
                                        + request.getServiceRequestId()
                        )
                );

        Attachment attachment = new Attachment();

        attachment.setServiceRequest(serviceRequest);

        attachment.setFileUrl(
                request.getFileUrl()
        );

        attachment.setFileType(
                request.getFileType()
        );

        attachment.setCreatedAt(
                LocalDateTime.now()
        );

        Attachment saved =
                attachmentRepository.save(attachment);

        return AttachmentMapper.toResponse(saved);
    }

    @Override
    public AttachmentResponse getAttachmentById(Long id) {

        Attachment attachment =
                attachmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Attachment not found with id: "
                                                + id
                                )
                        );

        return AttachmentMapper.toResponse(attachment);
    }

    @Override
    public List<AttachmentResponse>
    getAttachmentsByServiceRequestId(
            Long serviceRequestId) {

        return attachmentRepository
                .findByServiceRequestId(serviceRequestId)
                .stream()
                .map(AttachmentMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteAttachment(Long id) {

        Attachment attachment =
                attachmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Attachment not found with id: "
                                                + id
                                )
                        );

        attachmentRepository.delete(attachment);
    }
}