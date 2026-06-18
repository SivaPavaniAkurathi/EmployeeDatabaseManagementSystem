package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class consumercus
{
	@Id
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
private int cid;
	@Column
private String cname;
	@Column
private String cloc;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getCloc() {
		return cloc;
	}
	public void setCloc(String cloc) {
		this.cloc = cloc;
	}
	@Override
	public String toString() {
		return "consumercus [cid=" + cid + ", cname=" + cname + ", cloc=" + cloc + "]";
	}
	public consumercus() {
		super();
		// TODO Auto-generated constructor stub
	}
	public consumercus(int cid, String cname, String cloc) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.cloc = cloc;
	}

}
