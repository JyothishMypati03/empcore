package com.bridgelabz.empcore.service;

import com.bridgelabz.empcore.dto.PayrollRequestDTO;
import com.bridgelabz.empcore.dto.PayrollResponseDTO;
import com.bridgelabz.empcore.entity.Employee;
import com.bridgelabz.empcore.entity.Payroll;
import com.bridgelabz.empcore.exception.EmployeeNotFoundException;
import com.bridgelabz.empcore.exception.PayrollNotFoundException;
import com.bridgelabz.empcore.repository.EmployeeRepository;
import com.bridgelabz.empcore.repository.PayrollRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PayrollService {

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;

    public PayrollService(PayrollRepository payrollRepository,
                          EmployeeRepository employeeRepository) {

        this.payrollRepository = payrollRepository;
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public PayrollResponseDTO createPayroll(
            Long employeeId,
            PayrollRequestDTO request) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + employeeId
                        ));

        double netSalary =
                request.getBasicSalary()
                        + request.getAllowances()
                        - request.getDeductions();

        Payroll payroll = new Payroll();

        payroll.setBasicSalary(request.getBasicSalary());
        payroll.setAllowances(request.getAllowances());
        payroll.setDeductions(request.getDeductions());
        payroll.setNetSalary(netSalary);
        payroll.setPayrollDate(request.getPayrollDate());

        payroll.setEmployee(employee);

        Payroll savedPayroll = payrollRepository.save(payroll);

        return mapToResponse(savedPayroll, employeeId);
    }

    private PayrollResponseDTO mapToResponse(
            Payroll payroll,
            Long employeeId) {

        return new PayrollResponseDTO(
                payroll.getId(),
                employeeId,
                payroll.getBasicSalary(),
                payroll.getAllowances(),
                payroll.getDeductions(),
                payroll.getNetSalary(),
                payroll.getPayrollDate()
        );
    }

    public List<PayrollResponseDTO> getPayrollsByEmployeeId(Long employeeId) {

        employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + employeeId
                        ));

        List<Payroll> payrolls =
                payrollRepository.findByEmployeeId(employeeId);

        if (payrolls.isEmpty()) {
            throw new PayrollNotFoundException(
                    "Payroll not found for employee with id: "
                            + employeeId
            );
        }

        return payrolls.stream()
                .map(payroll ->
                        mapToResponse(payroll, employeeId)
                )
                .toList();
    }
}