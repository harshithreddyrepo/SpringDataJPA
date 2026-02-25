package com.telusko.SpringDataJpaMongoDB.dto;

public class CustomerDto {

	private String id;
	private Integer customerNo;
	private String name;
	private String city;
	
	
	public CustomerDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public CustomerDto(String id, Integer customerNo, String name, String city) {
		super();
		this.id = id;
		this.customerNo = customerNo;
		this.name = name;
		this.city = city;
	}



	public CustomerDto(Integer customerNo, String name, String city) {
		super();
		this.customerNo = customerNo;
		this.name = name;
		this.city = city;
	}

	

	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public Integer getCustomerNo() {
		return customerNo;
	}


	public void setCustomerNo(Integer customerNo) {
		this.customerNo = customerNo;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	@Override
	public String toString() {
		return "CustomerDto [customerNo=" + customerNo + ", name=" + name + ", city=" + city + "]";
	}
	
	
	
}
