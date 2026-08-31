package com.fixnow.FixNow.customerrequest.mapper;

import com.fixnow.FixNow.customerrequest.dto.AddressCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.AddressResponse;
import com.fixnow.FixNow.customerrequest.dto.AddressUpdateRequest;
import com.fixnow.FixNow.customerrequest.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public Address toEntity(AddressCreateRequest request) {

        Address address = new Address();

        address.setAddressLine(request.getAddressLine());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPostalCode(request.getPostalCode());
        address.setLatitude(request.getLatitude());
        address.setLongitude(request.getLongitude());
        address.setIsDefault(request.getIsDefault());

        return address;
    }

    public void updateEntity(Address address, AddressUpdateRequest request) {

        address.setAddressLine(request.getAddressLine());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPostalCode(request.getPostalCode());
        address.setLatitude(request.getLatitude());
        address.setLongitude(request.getLongitude());
        address.setIsDefault(request.getIsDefault());
    }

    public AddressResponse toResponse(Address address) {

        AddressResponse response = new AddressResponse();

        response.setId(address.getId());
        response.setAddressLine(address.getAddressLine());
        response.setCity(address.getCity());
        response.setState(address.getState());
        response.setPostalCode(address.getPostalCode());
        response.setLatitude(address.getLatitude());
        response.setLongitude(address.getLongitude());
        response.setIsDefault(address.getIsDefault());

        return response;
    }
}