package com.bridgelabz.empcore.service;

import com.bridgelabz.empcore.dto.AddressRequestDTO;
import com.bridgelabz.empcore.dto.AddressResponseDTO;
import com.bridgelabz.empcore.entity.Address;
import com.bridgelabz.empcore.entity.Employee;
import com.bridgelabz.empcore.exception.AddressNotFoundException;
import com.bridgelabz.empcore.exception.EmployeeNotFoundException;
import com.bridgelabz.empcore.repository.AddressRepository;
import com.bridgelabz.empcore.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final EmployeeRepository employeeRepository;

    public AddressService(AddressRepository addressRepository,
                          EmployeeRepository employeeRepository) {
        this.addressRepository = addressRepository;
        this.employeeRepository = employeeRepository;
    }

    public AddressResponseDTO addAddress(
            Long employeeId,
            AddressRequestDTO request) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + employeeId
                        ));

        Address address = new Address();

        address.setHouseNumber(request.getHouseNumber());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());

        Address savedAddress = addressRepository.save(address);

        employee.setAddress(savedAddress);
        employeeRepository.save(employee);

        return mapToResponse(savedAddress, employeeId);
    }

    private AddressResponseDTO mapToResponse(
            Address address,
            Long employeeId) {

        return new AddressResponseDTO(
                address.getId(),
                employeeId,
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getPincode()
        );
    }

    public AddressResponseDTO getAddress(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + employeeId
                        ));

        Address address = employee.getAddress();

        if (address == null) {
            throw new RuntimeException(
                    "Address not found for employee with id: " + employeeId
            );
        }

        return mapToResponse(address, employeeId);
    }

    public AddressResponseDTO updateAddress(
            Long employeeId,
            AddressRequestDTO request) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + employeeId
                        ));

        Address address = employee.getAddress();

        if (address == null) {
            throw new AddressNotFoundException(
                    "Address not found for employee with id: " + employeeId
            );
        }

        address.setHouseNumber(request.getHouseNumber());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());

        Address updatedAddress = addressRepository.save(address);

        return mapToResponse(updatedAddress, employeeId);
    }
}