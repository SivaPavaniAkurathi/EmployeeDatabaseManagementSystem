package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Employee
{
	@Autowired
	private JdbcTemplate template;
	@GetMapping("/getFormData")
	public String display()
	{
		return "EmployeeData";
	}
	@PostMapping("/save")
    @ResponseBody
    public String saveEmpData(@RequestParam int sno,@RequestParam  String name,@RequestParam  double salary,@RequestParam  String designation,@RequestParam  String location)
    {
		String qry="Insert into employee values(?,?,?,?,?)";
		template.update(qry,sno,name,salary,designation,location);
		return "Row created successfuly";
    }
}
