package com.amiya.spring_boot_demo.controller;

import com.amiya.spring_boot_demo.entity.Employee;
import com.amiya.spring_boot_demo.service.DepartmentService;
import com.amiya.spring_boot_demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeWebController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    // Список сотрудников
    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.fetchEmployeeList());
        return "employees";
    }

    // Форма добавления
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.fetchDepartmentList());
        return "add-employee";
    }

    // Сохранение
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // Форма редактирования
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentService.fetchDepartmentList());
        return "edit-employee";
    }

    // Обновление
    @PostMapping("/update/{id}")
    public String updateEmployee(@PathVariable Long id,
                                 @ModelAttribute Employee employee) {
        employeeService.updateEmployee(employee, id);
        return "redirect:/employees";
    }

    // Удаление
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployeeById(id);
        return "redirect:/employees";
    }
}