package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class MOdelController 
{
	@GetMapping("/getForm")
	public String showForm()
	{
		return "Productfile";
	}
	@GetMapping("/modelTest")
	public String displayModelFile(@ModelAttribute Product prod,Model model)
	{
		Product prod2=new Product(prod.getPid(),prod.getPname(),prod.getPrice());
		model.addAttribute("prod",prod2);
		return "ModelFile";
	}
}
