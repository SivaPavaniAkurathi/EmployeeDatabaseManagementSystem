package com.example.demo;

public class Employee
{
private int Eid;
private String Ename;
private String Epassword;
public int getEid() {
	return Eid;
}
public void setEid(int eid) {
	Eid = eid;
}
public String getEname() {
	return Ename;
}
public void setEname(String ename) {
	Ename = ename;
}
public String getEpassword() {
	return Epassword;
}
public void setEpassword(String epassword) {
	Epassword = epassword;
}
@Override
public String toString() {
	return "Employee [Eid=" + Eid + ", Ename=" + Ename + ", Epassword=" + Epassword + "]";
}

}
