package com.bridgelabz.empcore.controller;

import com.bridgelabz.empcore.dto.EmployeeRequestDTO;
import com.bridgelabz.empcore.dto.EmployeeResponseDTO;
import com.bridgelabz.empcore.dto.ExternalEmployeeDTO;
import com.bridgelabz.empcore.service.EmployeeService;
import com.bridgelabz.empcore.service.ExternalEmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ExternalEmployeeService externalEmployeeService;

    public EmployeeController(EmployeeService employeeService,
                              ExternalEmployeeService externalEmployeeService) {
        this.employeeService = employeeService;
        this.externalEmployeeService = externalEmployeeService;
    }
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO request) {

        EmployeeResponseDTO response =
                employeeService.createEmployee(request);

        return ResponseEntity
                .status(201)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/external-details")
    public ResponseEntity<ExternalEmployeeDTO> getExternalEmployeeDetails(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                externalEmployeeService.getExternalEmployee(id)
        );
    }
}