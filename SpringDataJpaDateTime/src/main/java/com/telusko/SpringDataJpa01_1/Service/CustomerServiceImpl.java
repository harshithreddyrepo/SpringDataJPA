package com.telusko.SpringDataJpa01_1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.SpringDataJpa01_1.dao.CustomerInfo;
import com.telusko.SpringDataJpa01_1.dao.CustomerRepo;

@Service
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private CustomerRepo repo;
	

	@Override
	public String registerCustomerInfo(CustomerInfo customer) {
		CustomerInfo save = repo.save(customer);
		return "Customer details got registered with id:"+save.getId()+"!";
	}

	@Override
	public Iterable<CustomerInfo> fetchAllCustomerDetails() {
		Iterable<CustomerInfo> all = repo.findAll();
		return all;
	}
	
}
