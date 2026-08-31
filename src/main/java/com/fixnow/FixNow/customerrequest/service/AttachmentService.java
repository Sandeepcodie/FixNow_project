package com.fixnow.FixNow.customerrequest.service;

import com.fixnow.FixNow.customerrequest.dto.AttachmentCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.AttachmentResponse;

import java.util.List;

public interface AttachmentService {

    AttachmentResponse createAttachment(
            AttachmentCreateRequest request
    );

    AttachmentResponse getAttachmentById(Long id);

    List<AttachmentResponse> getAttachmentsByServiceRequestId(
            Long serviceRequestId
    );

    void deleteAttachment(Long id);
}