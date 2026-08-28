package com.fixnow.FixNow.service.mapper;

import com.fixnow.FixNow.service.dto.ServiceCreateRequest;
import com.fixnow.FixNow.service.dto.ServiceResponse;
import com.fixnow.FixNow.service.dto.ServiceUpdateRequest;
import com.fixnow.FixNow.service.entity.Service;

import java.time.LocalDateTime;

public class ServiceMapper {

    public static Service toEntity(ServiceCreateRequest request) {

        Service service = new Service();

        service.setName(request.getName());
        service.setDescription(request.getDescription());
        service.setActive(true);

        LocalDateTime now = LocalDateTime.now();
        service.setCreatedAt(now);
        service.setUpdatedAt(now);

        return service;
    }

    public static void updateEntity(
            Service service,
            ServiceUpdateRequest request) {

        service.setName(request.getName());
        service.setDescription(request.getDescription());
        service.setUpdatedAt(LocalDateTime.now());
    }

    public static ServiceResponse toResponse(Service service) {

        ServiceResponse response = new ServiceResponse();

        response.setId(service.getId());
        response.setName(service.getName());
        response.setDescription(service.getDescription());
        response.setActive(service.getActive());
        response.setCreatedAt(service.getCreatedAt());
        response.setUpdatedAt(service.getUpdatedAt());

        return response;
    }
}