// Java Program to Illustrate DepartmentRepository File

// Importing package module to this code
package com.amiya.spring_boot_demo.repository;
// Importing required classes
import com.amiya.spring_boot_demo.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Annotation
@Repository

// Interface
public interface DepartmentRepository
        extends JpaRepository<Department, Long> {
}
