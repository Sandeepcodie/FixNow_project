package com.fixnow.FixNow.service.service.imp1;

import com.fixnow.FixNow.common.exception.DuplicateServiceException;
import com.fixnow.FixNow.common.exception.ServiceNotFoundException;
import com.fixnow.FixNow.service.dto.ServiceCreateRequest;
import com.fixnow.FixNow.service.dto.ServiceResponse;
import com.fixnow.FixNow.service.dto.ServiceUpdateRequest;
import com.fixnow.FixNow.service.entity.Service;
import com.fixnow.FixNow.service.mapper.ServiceMapper;
import com.fixnow.FixNow.service.repository.ServiceRepository;
import com.fixnow.FixNow.service.service.ServiceService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceServiceImpl(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public ServiceResponse createService(ServiceCreateRequest request) {
        if (serviceRepository.existsByName(request.getName())) {
            throw new DuplicateServiceException(
                    "Service already exists with name: " + request.getName()
            );
        }

        Service service = ServiceMapper.toEntity(request);

        Service savedService = serviceRepository.save(service);

        return ServiceMapper.toResponse(savedService);
    }

    @Override
    public ServiceResponse getServiceById(Long id) {

        Service service = serviceRepository.findById(id)
                .orElseThrow(() ->
                        new ServiceNotFoundException(
                                "Service not found with id: " + id
                        )
                );

        return ServiceMapper.toResponse(service);
    }

    @Override
    public List<ServiceResponse> getAllServices() {

        return serviceRepository.findAll()
                .stream()
                .map(ServiceMapper::toResponse)
                .toList();
    }

    @Override
    public ServiceResponse updateService(
            Long id,
            ServiceUpdateRequest request) {

        Service service = serviceRepository.findById(id)
                .orElseThrow(() ->
                        new ServiceNotFoundException(
                                "Service not found with id: " + id
                        )
                );

        if (!service.getName().equals(request.getName())
                && serviceRepository.existsByName(request.getName())) {

            throw new DuplicateServiceException(
                    "Service already exists with name: " + request.getName()
            );
        }

        ServiceMapper.updateEntity(service, request);

        Service updatedService = serviceRepository.save(service);

        return ServiceMapper.toResponse(updatedService);
    }

    @Override
    public void deactivateService(Long id) {

        Service service = serviceRepository.findById(id)
                .orElseThrow(() ->
                        new ServiceNotFoundException(
                                "Service not found with id: " + id
                        )
                );

        service.setActive(false);

        serviceRepository.save(service);
    }
}