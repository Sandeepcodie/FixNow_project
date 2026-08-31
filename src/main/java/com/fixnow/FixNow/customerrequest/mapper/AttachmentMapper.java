package com.fixnow.FixNow.customerrequest.mapper;

import com.fixnow.FixNow.customerrequest.dto.AttachmentResponse;
import com.fixnow.FixNow.customerrequest.entity.Attachment;

public class AttachmentMapper {

    private AttachmentMapper() {
    }

    public static AttachmentResponse toResponse(
            Attachment attachment) {

        AttachmentResponse response =
                new AttachmentResponse();

        response.setId(
                attachment.getId()
        );

        response.setServiceRequestId(
                attachment.getServiceRequest().getId()
        );

        response.setFileUrl(
                attachment.getFileUrl()
        );

        response.setFileType(
                attachment.getFileType()
        );

        response.setCreatedAt(
                attachment.getCreatedAt()
        );

        return response;
    }
}