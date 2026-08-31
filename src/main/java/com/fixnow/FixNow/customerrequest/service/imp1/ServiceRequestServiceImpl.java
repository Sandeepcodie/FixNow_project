package com.fixnow.FixNow.customerrequest.service.imp1;

import com.fixnow.FixNow.Identity.entity.CustomerProfile;
import com.fixnow.FixNow.Identity.repository.CustomerProfileRepository;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestResponse;
import com.fixnow.FixNow.customerrequest.dto.ServiceRequestUpdateRequest;
import com.fixnow.FixNow.customerrequest.entity.Address;
import com.fixnow.FixNow.customerrequest.entity.ServiceRequest;
import com.fixnow.FixNow.customerrequest.mapper.ServiceRequestMapper;
import com.fixnow.FixNow.customerrequest.repository.AddressRepository;
import com.fixnow.FixNow.customerrequest.repository.ServiceRequestRepository;
import com.fixnow.FixNow.customerrequest.service.ServiceRequestService;
import com.fixnow.FixNow.service.entity.Service;
import com.fixnow.FixNow.service.repository.ServiceRepository;

import java.time.LocalDateTime;
import java.util.List;

@org.springframework.stereotype.Service
public class ServiceRequestServiceImpl
        implements ServiceRequestService {

    private final ServiceRequestRepository serviceRequestRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final ServiceRepository serviceRepository;
    private final AddressRepository addressRepository;
    private final ServiceRequestMapper serviceRequestMapper;

    public ServiceRequestServiceImpl(
            ServiceRequestRepository serviceRequestRepository,
            CustomerProfileRepository customerProfileRepository,
            ServiceRepository serviceRepository,
            AddressRepository addressRepository,
            ServiceRequestMapper serviceRequestMapper
    ) {
        this.serviceRequestRepository = serviceRequestRepository;
        this.customerProfileRepository = customerProfileRepository;
        this.serviceRepository = serviceRepository;
        this.addressRepository = addressRepository;
        this.serviceRequestMapper = serviceRequestMapper;
    }

    @Override
    public ServiceRequestResponse createServiceRequest(
            ServiceRequestCreateRequest request) {

        CustomerProfile customerProfile =
                customerProfileRepository.findById(request.getCustomerId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer not found with id: "
                                                + request.getCustomerId()
                                )
                        );

        Service service =
                serviceRepository.findById(request.getServiceId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service not found with id: "
                                                + request.getServiceId()
                                )
                        );

        Address address =
                addressRepository.findById(request.getAddressId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Address not found with id: "
                                                + request.getAddressId()
                                )
                        );

        ServiceRequest serviceRequest =
                serviceRequestMapper.toEntity(request);

        serviceRequest.setCustomerProfile(customerProfile);
        serviceRequest.setService(service);
        serviceRequest.setAddress(address);

        ServiceRequest savedRequest =
                serviceRequestRepository.save(serviceRequest);

        return serviceRequestMapper.toResponse(savedRequest);
    }

    @Override
    public ServiceRequestResponse getServiceRequestById(Long id) {

        ServiceRequest serviceRequest =
                serviceRequestRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service request not found with id: "
                                                + id
                                )
                        );

        return serviceRequestMapper.toResponse(serviceRequest);
    }

    @Override
    public List<ServiceRequestResponse> getAllServiceRequests() {

        return serviceRequestRepository.findAll()
                .stream()
                .map(serviceRequestMapper::toResponse)
                .toList();
    }

    @Override
    public List<ServiceRequestResponse> getCustomerServiceRequests(
            Long customerId) {

        return serviceRequestRepository
                .findByCustomerProfileId(customerId)
                .stream()
                .map(serviceRequestMapper::toResponse)
                .toList();
    }

    @Override
    public ServiceRequestResponse updateServiceRequest(
            Long id,
            ServiceRequestUpdateRequest request) {

        ServiceRequest serviceRequest =
                serviceRequestRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service request not found with id: "
                                                + id
                                )
                        );

        serviceRequestMapper.updateEntity(
                serviceRequest,
                request
        );

        serviceRequest.setUpdatedAt(LocalDateTime.now());

        ServiceRequest updatedRequest =
                serviceRequestRepository.save(serviceRequest);

        return serviceRequestMapper.toResponse(updatedRequest);
    }

    @Override
    public void cancelServiceRequest(Long id) {

        ServiceRequest serviceRequest =
                serviceRequestRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Service request not found with id: "
                                                + id
                                )
                        );

        serviceRequest.setStatus("CANCELLED");
        serviceRequest.setUpdatedAt(LocalDateTime.now());

        serviceRequestRepository.save(serviceRequest);
    }
}