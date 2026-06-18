package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService 
{
@Autowired
public CustomerRepo repo;
public Customer saveCustomer(Customer customer)
{
	repo.save(customer);
	return customer;
}
}
