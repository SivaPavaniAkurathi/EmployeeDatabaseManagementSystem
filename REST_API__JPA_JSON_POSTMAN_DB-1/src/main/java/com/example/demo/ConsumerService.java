package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class ConsumerService
{
@Autowired
public ConsumerRepo repo;
public Consumer saveConsumer(Consumer consumer) 
{
	repo.save(consumer);
	return consumer;
	
}
}
