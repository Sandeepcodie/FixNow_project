package com.fixnow.FixNow.customerrequest.mapper;

import com.fixnow.FixNow.customerrequest.dto.ServiceRequestCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestResponse;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestUpdateRequest;
import com.fixnow.FixNow.customerrequest.entity.ServiceRequest;
import org.springframework.stereotype.Component;

@Component
public class ServiceRequestMapper {

    public ServiceRequest toEntity(
            ServiceRequestCreateRequest request) {

        ServiceRequest serviceRequest = new ServiceRequest();

        serviceRequest.setDescription(request.getDescription());

        return serviceRequest;
    }

    public void updateEntity(
            ServiceRequest serviceRequest,
            ServiceRequestUpdateRequest request) {

        serviceRequest.setDescription(request.getDescription());
    }

    public ServiceRequestResponse toResponse(
            ServiceRequest serviceRequest) {

        ServiceRequestResponse response =
                new ServiceRequestResponse();

        response.setId(serviceRequest.getId());

        response.setCustomerId(
                serviceRequest.getCustomerProfile().getId()
        );

        response.setServiceId(
                serviceRequest.getService().getId()
        );

        response.setAddressId(
                serviceRequest.getAddress().getId()
        );

        response.setDescription(
                serviceRequest.getDescription()
        );

        response.setStatus(
                serviceRequest.getStatus()
        );

        response.setCreatedAt(
                serviceRequest.getCreatedAt()
        );

        response.setUpdatedAt(
                serviceRequest.getUpdatedAt()
        );

        return response;
    }
}