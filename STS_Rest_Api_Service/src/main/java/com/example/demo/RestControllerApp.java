package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/restApi")
public class RestControllerApp 
{
	@RequestMapping("/getEmpData")
 /*public String display()
 {
	 return "Hii Rest Api !..";
 }
 */
	public List<Emp> display()
	{
		List<Emp> emp2=new ArrayList<>();
		emp2.add(new Emp(8900, "James", 98000));
		emp2.add(new Emp(1278, "Dennis", 45000));
		emp2.add(new Emp(3478, "Andy_Rubin", 76000));
	return emp2;
}
	@RequestMapping("/get2")
 public String display1()
 {
	 return "Hii Rest Api !..";
 }
	
}

