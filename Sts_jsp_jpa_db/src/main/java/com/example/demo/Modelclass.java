//model class
package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Modelclass
{
  @Id
  private int cid;
  private String cloc;
  private String cname;
  public int getCid() {
	return cid;
  }
  public void setCid(int cid) {
	this.cid = cid;
  }
  public String getCloc() {
	return cloc;
  }
  public void setCloc(String cloc) {
	this.cloc = cloc;
  }
  public String getCname() {
	return cname;
  }
  public void setCname(String cname) {
	this.cname = cname;
  }
  @Override
  public String toString() {
	return "Modelclass [cid=" + cid + ", cloc=" + cloc + ", cname=" + cname + "]";
  }
  public Modelclass(int cid, String cloc, String cname) {
	super();
	this.cid = cid;
	this.cloc = cloc;
	this.cname = cname;
  }
  public Modelclass() {
	super();
	// TODO Auto-generated constructor stub
  }
  
   
  
}
