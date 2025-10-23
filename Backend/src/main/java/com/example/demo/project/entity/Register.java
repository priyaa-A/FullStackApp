package com.example.demo.project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Register {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	private String courseId;
	private String name;
	private String email;
	private String registerDate;
	private double fees;
	private double  payFees;
	private double  balanceFees;
    
	public Register()
	{
		
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRegisterDate() {
		return registerDate;
	}
	public void setRegisterDate(String registerDate) {
		this.registerDate = registerDate;
	}
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
	}
	public double getPayFees() {
		return payFees;
	}
	public void setPayFees(double payFees) {
		this.payFees = payFees;
	}
	public double getBalancefees() {
		return balanceFees;
	}
	public void setBalancefees(double balancefees) {
		this.balanceFees = balancefees;
	}
	
}
