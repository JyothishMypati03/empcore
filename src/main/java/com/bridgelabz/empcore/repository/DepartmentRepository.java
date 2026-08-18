package com.bridgelabz.empcore.repository;

import com.bridgelabz.empcore.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}