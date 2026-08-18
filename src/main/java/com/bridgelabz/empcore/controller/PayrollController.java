package com.bridgelabz.empcore.controller;

import com.bridgelabz.empcore.dto.PayrollRequestDTO;
import com.bridgelabz.empcore.dto.PayrollResponseDTO;
import com.bridgelabz.empcore.service.PayrollService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees/{employeeId}/payroll")
public class PayrollController {

    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @PostMapping
    public ResponseEntity<PayrollResponseDTO> createPayroll(
            @PathVariable Long employeeId,
            @Valid @RequestBody PayrollRequestDTO request) {

        PayrollResponseDTO response =
                payrollService.createPayroll(employeeId, request);

        return ResponseEntity
                .status(201)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<PayrollResponseDTO>> getPayrolls(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                payrollService.getPayrollsByEmployeeId(employeeId)
        );
    }
}