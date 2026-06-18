package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StsJdbcDbApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(StsJdbcDbApplication.class, args);
		EmpDao dao=(EmpDao)context.getBean(EmpDao.class);
		java.util.Scanner sc=new java.util.Scanner(System.in);
		int sno=sc.nextInt();
		String name=sc.next();
		double salary=sc.nextDouble();
		String designation=sc.next();
		String location=sc.next();
		Emp emp=new Emp();
		emp.setSno(sno);
		emp.setName(name);
		emp.setSalary(salary);
		emp.setDesignation(designation);
		emp.setLocation(location);
		System.out.print(dao.save(emp));
	}

}
