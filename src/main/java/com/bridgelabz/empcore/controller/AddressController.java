package com.bridgelabz.empcore.controller;

import com.bridgelabz.empcore.dto.AddressRequestDTO;
import com.bridgelabz.empcore.dto.AddressResponseDTO;
import com.bridgelabz.empcore.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees/{employeeId}/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping
    public ResponseEntity<AddressResponseDTO> addAddress(
            @PathVariable Long employeeId,
            @Valid @RequestBody AddressRequestDTO request) {

        AddressResponseDTO response =
                addressService.addAddress(employeeId, request);

        return ResponseEntity
                .status(201)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<AddressResponseDTO> getAddress(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                addressService.getAddress(employeeId)
        );
    }

    @PutMapping
    public ResponseEntity<AddressResponseDTO> updateAddress(
            @PathVariable Long employeeId,
            @Valid @RequestBody AddressRequestDTO request) {

        return ResponseEntity.ok(
                addressService.updateAddress(employeeId, request)
        );
    }
}