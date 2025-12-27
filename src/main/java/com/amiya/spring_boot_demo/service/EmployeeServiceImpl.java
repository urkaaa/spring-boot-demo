package com.amiya.spring_boot_demo.service;

import com.amiya.spring_boot_demo.entity.Employee;
import com.amiya.spring_boot_demo.exception.ResourceNotFoundException;
import com.amiya.spring_boot_demo.repository.DepartmentRepository;
import com.amiya.spring_boot_demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Employee saveEmployee(Employee employee) {
        // Проверяем существование отдела
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            departmentRepository.findById(employee.getDepartment().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Department not found with id: " + employee.getDepartment().getId()));
        }
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> fetchEmployeeList() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Employee employee, Long employeeId) {
        Employee empDB = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + employeeId));

        if (employee.getFirstName() != null && !employee.getFirstName().isEmpty()) {
            empDB.setFirstName(employee.getFirstName());
        }
        if (employee.getLastName() != null && !employee.getLastName().isEmpty()) {
            empDB.setLastName(employee.getLastName());
        }
        if (employee.getEmail() != null && !employee.getEmail().isEmpty()) {
            empDB.setEmail(employee.getEmail());
        }
        if (employee.getHireDate() != null) {
            empDB.setHireDate(employee.getHireDate());
        }
        if (employee.getPosition() != null && !employee.getPosition().isEmpty()) {
            empDB.setPosition(employee.getPosition());
        }
        if (employee.getSalary() != null) {
            empDB.setSalary(employee.getSalary());
        }
        if (employee.getDepartment() != null) {
            empDB.setDepartment(employee.getDepartment());
        }

        return employeeRepository.save(empDB);
    }

    @Override
    public void deleteEmployeeById(Long employeeId) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException("Employee not found with id: " + employeeId);
        }
        employeeRepository.deleteById(employeeId);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));
    }

    @Override
    public List<Employee> getEmployeesByDepartmentId(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }

    @Override
    public List<Employee> getEmployeesByPosition(String position) {
        return employeeRepository.findByPosition(position);
    }

    @Override
    public List<Employee> searchEmployeesByLastName(String lastName) {
        return employeeRepository.findByLastNameContainingIgnoreCase(lastName);
    }
}