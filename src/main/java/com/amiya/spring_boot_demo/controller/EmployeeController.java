package com.amiya.spring_boot_demo.controller;

import com.amiya.spring_boot_demo.entity.Employee;
import com.amiya.spring_boot_demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @GetMapping
    public List<Employee> fetchEmployeeList() {
        return employeeService.fetchEmployeeList();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable("id") Long employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@RequestBody Employee employee,
                                   @PathVariable("id") Long employeeId) {
        return employeeService.updateEmployee(employee, employeeId);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeById(@PathVariable("id") Long employeeId) {
        employeeService.deleteEmployeeById(employeeId);
        return "Employee deleted successfully!";
    }

    @GetMapping("/department/{departmentId}")
    public List<Employee> getEmployeesByDepartment(@PathVariable("departmentId") Long departmentId) {
        return employeeService.getEmployeesByDepartmentId(departmentId);
    }

    @GetMapping("/position/{position}")
    public List<Employee> getEmployeesByPosition(@PathVariable("position") String position) {
        return employeeService.getEmployeesByPosition(position);
    }

    @GetMapping("/search")
    public List<Employee> searchEmployeesByLastName(@RequestParam("lastName") String lastName) {
        return employeeService.searchEmployeesByLastName(lastName);
    }
}