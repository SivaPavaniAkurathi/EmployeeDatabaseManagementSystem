package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class JpaController {
	@Autowired
private CompanyRepo repo;
	@GetMapping("/getForm")
	public String showForm(Model model)
	{
		model.addAttribute("comp",new Company());
		return "CompanyData";
		
	}
	
	@PostMapping("/save")
	@ResponseBody
	public String save(@ModelAttribute Company comp)
	{
		repo.save(comp);
		return "Row Created";
	}

}