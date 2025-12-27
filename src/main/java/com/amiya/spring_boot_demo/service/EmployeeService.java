package com.amiya.spring_boot_demo.service;

import com.amiya.spring_boot_demo.entity.Employee;
import java.util.List;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> fetchEmployeeList();
    Employee updateEmployee(Employee employee, Long employeeId);
    void deleteEmployeeById(Long employeeId);
    Employee getEmployeeById(Long id);
    List<Employee> getEmployeesByDepartmentId(Long departmentId);
    List<Employee> getEmployeesByPosition(String position);
    List<Employee> searchEmployeesByLastName(String lastName);
}