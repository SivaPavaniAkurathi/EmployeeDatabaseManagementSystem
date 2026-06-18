package com.example.demo;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class EMP implements Serializable
{
	@Value("123")
	private int Eid;
	@Value("Pavani")
	private String Ename;
	@Value("987654")
	private double Esalary;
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
	public double getEsalary() {
		return Esalary;
	}
	public void setEsalary(double esalary) {
		Esalary = esalary;
	}
	@Override
	public String toString() {
		return "EMP [Eid=" + Eid + ", Ename=" + Ename + ", Esalary=" + Esalary + "]";
	}
	public EMP(int eid, String ename, double esalary) {
		super();
		Eid = eid;
		Ename = ename;
		Esalary = esalary;
	}
	public EMP() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
