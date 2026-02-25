package com.telusko.SpringDataJpa01_1.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CustomerInfo {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer id;
	private String name;
	private LocalDateTime dob;
	private LocalTime regTime;
	private LocalDate regDate;
	
	
	
	public CustomerInfo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CustomerInfo(String name, LocalDateTime dob, LocalTime regTime, LocalDate regDate) {
		super();
		this.name = name;
		this.dob = dob;
		this.regTime = regTime;
		this.regDate = regDate;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public LocalDateTime getDob() {
		return dob;
	}

	public LocalTime getRegTime() {
		return regTime;
	}

	public LocalDate getRegDate() {
		return regDate;
	}

	@Override
	public String toString() {
		return "CustomerInfo [id=" + id + ", name=" + name + ", dob=" + dob + ", regTime=" + regTime + ", regDate="
				+ regDate + "]";
	}
	
	
	
	
	
	
}
