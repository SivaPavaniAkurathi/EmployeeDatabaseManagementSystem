package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/restApiJson")
public class consumercusController
{
	@Autowired
public consumercusService service;
	@PostMapping("/sendData")
public consumercus saveData(@RequestBody consumercus cus)
{
	return service.saveconsumercus(cus);
}
}
