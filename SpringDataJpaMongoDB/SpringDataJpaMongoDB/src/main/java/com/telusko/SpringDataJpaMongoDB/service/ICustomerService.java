package com.telusko.SpringDataJpaMongoDB.service;

import com.telusko.SpringDataJpaMongoDB.dto.CustomerDto;

public interface ICustomerService {

	public String registerCustomer(CustomerDto customer);
	
}
