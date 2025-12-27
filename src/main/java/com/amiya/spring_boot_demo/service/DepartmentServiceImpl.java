package com.amiya.spring_boot_demo.service;

import com.amiya.spring_boot_demo.entity.Department;
import com.amiya.spring_boot_demo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> fetchDepartmentList() {
        return departmentRepository.findAll();
    }

    @Override
    public Department updateDepartment(Department department, Long departmentId) {
        Department depDB = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        if (department.getName() != null && !department.getName().isEmpty()) {
            depDB.setName(department.getName());
        }
        if (department.getAddress() != null && !department.getAddress().isEmpty()) {
            depDB.setAddress(department.getAddress());
        }
        if (department.getCode() != null && !department.getCode().isEmpty()) {
            depDB.setCode(department.getCode());
        }

        return departmentRepository.save(depDB);
    }

    @Override
    public void deleteDepartmentById(Long departmentId) {
        departmentRepository.deleteById(departmentId);
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }
}