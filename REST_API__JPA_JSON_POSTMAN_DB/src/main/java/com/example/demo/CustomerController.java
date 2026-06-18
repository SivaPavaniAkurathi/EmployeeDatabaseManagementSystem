package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("restApiJson")
public class CustomerController
{
@Autowired
public CustomerService service;
@PostMapping("/sendData")
public Customer saveData(@RequestBody Customer cus)
{
	return service.saveCustomer(cus);
}

}
