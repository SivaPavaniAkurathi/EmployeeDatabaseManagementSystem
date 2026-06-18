package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class consumercusService 
{
@Autowired
public consumercusRepo repo;
public consumercus saveconsumercus(consumercus con)
{
	repo.save(con);
	return con;
}
}
