package com.fixnow.FixNow.customerrequest.service;

import com.fixnow.FixNow.customerrequest.dto.ServiceRequestCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestResponse;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestUpdateRequest;

import java.util.List;

public interface ServiceRequestService {

    ServiceRequestResponse createServiceRequest(
            ServiceRequestCreateRequest request
    );

    ServiceRequestResponse getServiceRequestById(Long id);

    List<ServiceRequestResponse> getAllServiceRequests();

    List<ServiceRequestResponse> getCustomerServiceRequests(Long customerId);

    ServiceRequestResponse updateServiceRequest(
            Long id,
            ServiceRequestUpdateRequest request
    );

    void cancelServiceRequest(Long id);
}