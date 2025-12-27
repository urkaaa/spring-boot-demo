package com.amiya.spring_boot_demo.repository;

import com.amiya.spring_boot_demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentId(Long departmentId);

    List<Employee> findByPosition(String position);

    List<Employee> findByLastNameContainingIgnoreCase(String lastName);

    List<Employee> findByEmail(String email);
}