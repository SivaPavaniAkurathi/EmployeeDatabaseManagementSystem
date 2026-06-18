package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("restApiJson")
public class ConsumerController
{
@Autowired
public ConsumerService service;
@PostMapping("/sendData")
public Consumer saveData(@RequestBody Consumer cos)
{
	return service.saveConsumer(cos);
}
}
