package com.ems.controller;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.EmployeeServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

    private EmployeeService service =
            new EmployeeServiceImpl();

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/employees")
    public String getAllEmployees(Model model) {

        model.addAttribute(
                "employees",
                service.getAllEmployees()
        );

        return "employeeList";
    }

    // ADD THIS METHOD
    @GetMapping("/addEmployee")
    public String showForm() {
        return "employeeForm";
    }

    // ADD THIS METHOD
    @PostMapping("/saveEmployee")
    public String saveEmployee(Employee employee) {

        service.saveEmployee(employee);

        return "redirect:/employees";
    }
}