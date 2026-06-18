package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/login")
    public String loginPage() {
        return "admin-login";
    }

    @PostMapping("/login")
    public String adminLogin(
            @RequestParam String username,
            @RequestParam String password) {

        if(username.equals("admin")
                && password.equals("admin123")) {
            return "redirect:/admin/dashboard";
        }

        return "admin-login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<Employee> list =
                service.getAllEmployees();

        model.addAttribute("employees", list);

        return "admin-dashboard";
    }

    @GetMapping("/add")
    public String addPage(Model model) {

        model.addAttribute("employee",
                new Employee());

        return "add-employee";
    }

    @PostMapping("/save")
    public String save(Employee emp) {

        service.saveEmployee(emp);

        return "redirect:/admin/dashboard";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        service.deleteEmployee(id);

        return "redirect:/admin/dashboard";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model) {

        Employee emp =
                service.getEmployee(id);

        model.addAttribute("employee", emp);

        return "edit-employee";
    }

    @PostMapping("/update")
    public String update(Employee emp) {

        service.saveEmployee(emp);

        return "redirect:/admin/dashboard";
    }
}