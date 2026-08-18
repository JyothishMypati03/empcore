package com.bridgelabz.empcore.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "payrolls")
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double basicSalary;

    @Column(nullable = false)
    private double allowances;

    @Column(nullable = false)
    private double deductions;

    @Column(nullable = false)
    private double netSalary;

    @Column(nullable = false)
    private LocalDate payrollDate;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    public Payroll() {
    }

    public Payroll(double basicSalary,
                   double allowances,
                   double deductions,
                   double netSalary,
                   LocalDate payrollDate) {

        this.basicSalary = basicSalary;
        this.allowances = allowances;
        this.deductions = deductions;
        this.netSalary = netSalary;
        this.payrollDate = payrollDate;
    }

    public Long getId() {
        return id;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getAllowances() {
        return allowances;
    }

    public void setAllowances(double allowances) {
        this.allowances = allowances;
    }

    public double getDeductions() {
        return deductions;
    }

    public void setDeductions(double deductions) {
        this.deductions = deductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public LocalDate getPayrollDate() {
        return payrollDate;
    }

    public void setPayrollDate(LocalDate payrollDate) {
        this.payrollDate = payrollDate;
    }


    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}