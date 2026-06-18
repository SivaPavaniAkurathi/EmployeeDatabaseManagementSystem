package com.example.demo;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("employee",
                new Employee());

        return "register";
    }

    @PostMapping("/register")
    public String register(Employee emp) {

        service.saveEmployee(emp);

        return "user-login";
    }

    @GetMapping("/login")
    public String loginPage() {

        return "user-login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        Employee emp =
                service.login(email,password);

        if(emp != null) {

            model.addAttribute("user", emp);

            return "user-dashboard";
        }

        return "user-login";
    }
}
