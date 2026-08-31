package com.fixnow.FixNow.customerrequest.service;

import com.fixnow.FixNow.Identity.entity.CustomerProfile;
import com.fixnow.FixNow.Identity.repository.CustomerProfileRepository;
import com.fixnow.FixNow.customerrequest.dto.AddressCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.AddressResponse;
import com.fixnow.FixNow.customerrequest.dto.AddressUpdateRequest;
import com.fixnow.FixNow.customerrequest.entity.Address;
import com.fixnow.FixNow.customerrequest.mapper.AddressMapper;
import com.fixnow.FixNow.customerrequest.repository.AddressRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AddressService {
    private final CustomerProfileRepository customerProfileRepository;
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    public AddressService(
            CustomerProfileRepository customerProfileRepository, AddressRepository addressRepository,
            AddressMapper addressMapper
    ) {
        this.customerProfileRepository = customerProfileRepository;
        this.addressRepository = addressRepository;
        this.addressMapper = addressMapper;
    }

    public AddressResponse createAddress(
            Long customerId,
            AddressCreateRequest request
    ) {

        CustomerProfile customerProfile =
                customerProfileRepository.findById(customerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer profile not found with id: " + customerId
                                )
                        );

        Address address = addressMapper.toEntity(request);

        address.setCustomerProfile(customerProfile);
        address.setCreatedAt(LocalDateTime.now());
        address.setUpdatedAt(LocalDateTime.now());

        Address savedAddress = addressRepository.save(address);

        return addressMapper.toResponse(savedAddress);
    }

    public List<AddressResponse> getCustomerAddresses(Long customerId) {

        List<Address> addresses =
                addressRepository.findByCustomerProfileId(customerId);

        return addresses.stream()
                .map(addressMapper::toResponse)
                .toList();
    }

    public AddressResponse getAddressById(Long addressId) {

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));

        return addressMapper.toResponse(address);
    }

    public AddressResponse updateAddress(
            Long addressId,
            AddressUpdateRequest request
    ) {

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));

        addressMapper.updateEntity(address, request);

        Address updatedAddress = addressRepository.save(address);

        return addressMapper.toResponse(updatedAddress);
    }

    public void deleteAddress(Long addressId) {

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));

        addressRepository.delete(address);
    }
}