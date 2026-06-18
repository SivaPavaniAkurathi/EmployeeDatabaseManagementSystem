package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Company
{
	@Id
	private int Cid;
	private String Cname;
	private String Cloc;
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
	public Company(int cid, String cname, String cloc) {
		super();
		Cid = cid;
		Cname = cname;
		Cloc = cloc;
	}
	public Company() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Company [Cid=" + Cid + ", Cname=" + Cname + ", Cloc=" + Cloc + "]";
	}
	  
}
