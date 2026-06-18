/*package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class JspController {
	@GetMapping("/sampleTest")
	
public String showMessage()
{
	return "Sample";
}
	@GetMapping("/get")
public String getMessage(Model model)
{
	model.addAttribute("cid", "1234");
	model.addAttribute("cloc","Hyd");
	model.addAttribute("cname", "James");
	return "Sample1";
	
}
}*/
JspController.java
--------------------------------
package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class JspController {

	@Autowired
	private employeeRepo repo;

	@GetMapping("/")
	public String home() {

		return "form";
	}

	@PostMapping("/save")
	public String save(

			@RequestParam int id,
			@RequestParam String name,
			@RequestParam double salary,

			Model model) {

		employee e = new employee();

		e.setId(id);
		e.setName(name);
		e.setSalary(salary);

		// save into database
		repo.save(e);

		// fetch all rows
		List<employee> list = repo.findAll();

		// send to jsp
		model.addAttribute("data", list);

		return "display";
	}
}