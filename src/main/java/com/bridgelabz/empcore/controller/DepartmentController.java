package com.bridgelabz.empcore.controller;

import com.bridgelabz.empcore.entity.Department;
import com.bridgelabz.empcore.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<Department> createDepartment(
            @RequestParam String name) {

        Department department =
                departmentService.createDepartment(name);

        return ResponseEntity
                .status(201)
                .body(department);
    }
}