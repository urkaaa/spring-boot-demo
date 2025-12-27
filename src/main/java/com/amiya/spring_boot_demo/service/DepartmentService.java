package com.amiya.spring_boot_demo.service;

import com.amiya.spring_boot_demo.entity.Department;
import java.util.List;

public interface DepartmentService {
    Department saveDepartment(Department department);
    List<Department> fetchDepartmentList();
    Department updateDepartment(Department department, Long departmentId);
    void deleteDepartmentById(Long departmentId);
    Department getDepartmentById(Long id);
}