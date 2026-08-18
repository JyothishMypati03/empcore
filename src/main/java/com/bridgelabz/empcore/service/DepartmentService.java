package com.bridgelabz.empcore.service;

import com.bridgelabz.empcore.entity.Department;
import com.bridgelabz.empcore.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department createDepartment(String name) {

        Department department = new Department(name);

        return departmentRepository.save(department);
    }
}