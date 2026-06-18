package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Customer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cid;

    @Column
    private String cname;

    @Column
    private String cloc;


	public Integer getCid() {
		return cid;
	}

	public void setCid(Integer cid) {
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
		return "Customer [cid=" + cid + ", cname=" + cname + ", cloc=" + cloc + "]";
	}

	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Customer(Integer cid, String cname, String cloc) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.cloc = cloc;
	}

	

	
}