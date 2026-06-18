package com.example.demo;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Company implements Serializable
{
	@Value("987")
private int Cid;
	@Value("Dell")
private String Cname;
	@Value("Hyderabad")
private String Cloc;
private EMP emp;
public int getCid() {
	return Cid;
}
public void setCid(int cid) {
	Cid = cid;
}
public String getCname() {
	return Cname;
}
public void setCname(String cname) {
	Cname = cname;
}
public String getCloc() {
	return Cloc;
}
public void setCloc(String cloc) {
	Cloc = cloc;
}
public EMP getEmp() {
	return emp;
}
public void setEmp(EMP emp) {
	this.emp = emp;
}
@Override
public String toString() {
	return "Company [Cid=" + Cid + ", Cname=" + Cname + ", Cloc=" + Cloc + ", emp=" + emp + "]";
}
public Company() {
	super();
	// TODO Auto-generated constructor stub
}


}
