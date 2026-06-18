package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Consumer
{
	@Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
private int Cid;
	@Column
private String Cname;
	@Column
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
@Override
public String toString() {
	return "Consumer [Cid=" + Cid + ", Cname=" + Cname + ", Cloc=" + Cloc + "]";
}
public Consumer() {
	super();
	// TODO Auto-generated constructor stub
}
public Consumer(int cid, String cname, String cloc) {
	super();
	Cid = cid;
	Cname = cname;
	Cloc = cloc;
}

}
