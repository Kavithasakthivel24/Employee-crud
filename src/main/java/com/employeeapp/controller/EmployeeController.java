package com.employeeapp.controller;

import com.employeeapp.model.Employee;
import com.employeeapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Home page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("employee", new Employee());
        return "index";
    }

    // CREATE
    @PostMapping("/save")
    public String save(@ModelAttribute Employee employee) {
        service.save(employee);
        return "redirect:/list";
    }

    // READ ALL
    @GetMapping("/list")
    public String list(Model model) {
        List<Employee> employees = service.getAll();
        model.addAttribute("employees", employees);
        return "list";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "redirect:/list";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        Employee emp = service.getById(id);
        model.addAttribute("employee", emp);
        return "index";
    }
}