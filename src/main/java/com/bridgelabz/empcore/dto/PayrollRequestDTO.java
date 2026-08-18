package com.bridgelabz.empcore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class PayrollRequestDTO {

    @NotNull(message = "Basic salary is required")
    @Positive(message = "Basic salary must be positive")
    private Double basicSalary;

    @NotNull(message = "Allowances are required")
    @Positive(message = "Allowances must be positive")
    private Double allowances;

    @NotNull(message = "Deductions are required")
    @Positive(message = "Deductions must be positive")
    private Double deductions;

    @NotNull(message = "Payroll date is required")
    private LocalDate payrollDate;

    public PayrollRequestDTO() {
    }

    public Double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(Double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Double getAllowances() {
        return allowances;
    }

    public void setAllowances(Double allowances) {
        this.allowances = allowances;
    }

    public Double getDeductions() {
        return deductions;
    }

    public void setDeductions(Double deductions) {
        this.deductions = deductions;
    }

    public LocalDate getPayrollDate() {
        return payrollDate;
    }

    public void setPayrollDate(LocalDate payrollDate) {
        this.payrollDate = payrollDate;
    }
}