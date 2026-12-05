package com.example.employeemanagement.controller;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmployeeWebController {

    private final EmployeeService employeeService;

    public EmployeeWebController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping({"/", "/employees"})
    public String listEmployees(@RequestParam(required = false) String keyword,
                                @RequestParam(required = false) Long departmentId,
                                Model model) {
        model.addAttribute("employees", employeeService.searchEmployees(keyword, departmentId));
        model.addAttribute("departments", employeeService.getAllDepartments());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedDepartmentId", departmentId);
        return "employees";
    }

    @GetMapping("/employees/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", employeeService.getAllDepartments());
        model.addAttribute("pageTitle", "Add New Employee");
        return "employee-form";
    }

    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("employee", employeeService.getEmployeeById(id));
        model.addAttribute("departments", employeeService.getAllDepartments());
        model.addAttribute("pageTitle", "Edit Employee");
        return "employee-form";
    }

    @PostMapping("/employees/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", employeeService.getAllDepartments());
            model.addAttribute("pageTitle", employee.getId() == null ? "Add New Employee" : "Edit Employee");
            return "employee-form";
        }
        employeeService.saveEmployee(employee);
        redirectAttributes.addFlashAttribute("successMessage", "Employee saved successfully!");
        return "redirect:/employees";
    }

    @PostMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        employeeService.deleteEmployee(id);
        redirectAttributes.addFlashAttribute("successMessage", "Employee deleted successfully!");
        return "redirect:/employees";
    }

    @PostMapping("/departments/add")
    public String addDepartment(@RequestParam String name,
                                @RequestParam(required = false) String location,
                                RedirectAttributes redirectAttributes) {
        if (name != null && !name.isBlank()) {
            employeeService.saveDepartment(new Department(name.trim(), location != null ? location.trim() : ""));
            redirectAttributes.addFlashAttribute("successMessage", "Department added!");
        }
        return "redirect:/employees";
    }
}