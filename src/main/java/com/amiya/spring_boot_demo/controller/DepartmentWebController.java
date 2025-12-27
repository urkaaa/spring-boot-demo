package com.amiya.spring_boot_demo.controller;

import com.amiya.spring_boot_demo.entity.Department;
import com.amiya.spring_boot_demo.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
public class DepartmentWebController {

    @Autowired
    private DepartmentService departmentService;

    // Главная страница со списком
    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments", departmentService.fetchDepartmentList());
        return "departments";
    }

    // Показать форму добавления
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("department", new Department());
        return "add-department";
    }

    // Обработка добавления
    @PostMapping("/save")
    public String saveDepartment(@ModelAttribute Department department) {
        departmentService.saveDepartment(department);
        return "redirect:/departments";
    }

    // Показать форму редактирования
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Department department = departmentService.getDepartmentById(id);
        model.addAttribute("department", department);
        return "edit-department";
    }

    // Обработка редактирования
    @PostMapping("/update/{id}")
    public String updateDepartment(@PathVariable Long id,
                                   @ModelAttribute Department department) {
        departmentService.updateDepartment(department, id);
        return "redirect:/departments";
    }

    // Удаление отдела
    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartmentById(id);
        return "redirect:/departments";
    }
}