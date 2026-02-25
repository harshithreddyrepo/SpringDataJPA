package com.telusko.SpringDataJpa01_1.Service;

import com.telusko.SpringDataJpa01_1.dao.CustomerInfo;

public interface ICustomerService {
  
	public String registerCustomerInfo(CustomerInfo customer);
	
	public Iterable<CustomerInfo> fetchAllCustomerDetails();
	
}
