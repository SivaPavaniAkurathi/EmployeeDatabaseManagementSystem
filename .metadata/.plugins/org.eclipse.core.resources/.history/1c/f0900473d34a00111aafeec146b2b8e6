package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmpDao
{
@Autowired
private JdbcTemplate template;
public String save(Emp emp)
{
	String qry="insert into employee values(?,?,?,?,?)";
	template.update(qry,emp.getSno(),emp.getName(),emp.getSalary(),emp.getDesignation(),emp.getLocation());
	return "Row Created";
}
}
