package com.example.demo;

public class EMPLOYEE 
{
private int sno;
private String name;
private double salaray ;
private String desigination;
private String location;
public int getSno() {
	return sno;
}
public void setSno(int sno) {
	this.sno = sno;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getSalaray() {
	return salaray;
}
public void setSalaray(double salaray) {
	this.salaray = salaray;
}
public String getDesigination() {
	return desigination;
}
public void setDesigination(String desigination) {
	this.desigination = desigination;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public EMPLOYEE() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "EMPLOYEE [sno=" + sno + ", name=" + name + ", salaray=" + salaray + ", desigination=" + desigination
			+ ", location=" + location + "]";
}

}
