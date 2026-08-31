package com.fixnow.FixNow.customerrequest.repository;

import com.fixnow.FixNow.customerrequest.entity.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByCustomerProfileId(Long customerId);
}