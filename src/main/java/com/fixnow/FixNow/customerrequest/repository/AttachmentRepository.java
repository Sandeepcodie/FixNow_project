package com.fixnow.FixNow.customerrequest.repository;

import com.fixnow.FixNow.customerrequest.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttachmentRepository
        extends JpaRepository<Attachment, Long> {

    List<Attachment> findByServiceRequestId(Long serviceRequestId);
}