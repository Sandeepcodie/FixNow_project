package com.fixnow.FixNow.customerrequest.controller;

import com.fixnow.FixNow.customerrequest.dto.AddressCreateRequest;
import com.fixnow.FixNow.customerrequest.dto.AddressResponse;
import com.fixnow.FixNow.customerrequest.dto.AddressUpdateRequest;
import com.fixnow.FixNow.customerrequest.service.AddressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping("/customers/{customerId}/addresses")
    public ResponseEntity<AddressResponse> createAddress(
            @PathVariable Long customerId,
            @RequestBody AddressCreateRequest request
    ) {

        AddressResponse response =
                addressService.createAddress(customerId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/customers/{customerId}/addresses")
    public ResponseEntity<List<AddressResponse>> getCustomerAddresses(
            @PathVariable Long customerId
    ) {

        List<AddressResponse> response =
                addressService.getCustomerAddresses(customerId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/addresses/{addressId}")
    public ResponseEntity<AddressResponse> getAddressById(
            @PathVariable Long addressId
    ) {

        AddressResponse response =
                addressService.getAddressById(addressId);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/addresses/{addressId}")
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable Long addressId,
            @RequestBody AddressUpdateRequest request
    ) {

        AddressResponse response =
                addressService.updateAddress(addressId, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable Long addressId
    ) {

        addressService.deleteAddress(addressId);

        return ResponseEntity.noContent().build();
    }
}