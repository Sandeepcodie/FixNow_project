package com.fixnow.FixNow.service.service;

import com.fixnow.FixNow.service.dto.ServiceCreateRequest;
import com.fixnow.FixNow.service.dto.ServiceResponse;
import com.fixnow.FixNow.service.dto.ServiceUpdateRequest;

import java.util.List;

public interface ServiceService {

    ServiceResponse createService(ServiceCreateRequest request);

    ServiceResponse getServiceById(Long id);

    List<ServiceResponse> getAllServices();

    ServiceResponse updateService(Long id, ServiceUpdateRequest request);

    void deactivateService(Long id);
}