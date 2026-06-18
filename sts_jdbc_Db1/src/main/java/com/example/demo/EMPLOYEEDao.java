package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class EMPLOYEEDao {
@Autowired
private JdbcTemplate template;
private String save(EMPLOYEE emp)
{
	String qry="insert into  employee values(?,?,?,?)";
   template.update(qry,emp.getSno(),emp.getName(),emp.getSalaray(),emp.getDesigination(),emp.getLocation());
   return "Row Created";
}
}
