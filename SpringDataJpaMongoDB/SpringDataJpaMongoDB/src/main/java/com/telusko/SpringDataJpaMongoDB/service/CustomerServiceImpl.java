package com.telusko.SpringDataJpaMongoDB.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.SpringDataJpaMongoDB.dao.Customer;
import com.telusko.SpringDataJpaMongoDB.dao.CustomerRepo;
import com.telusko.SpringDataJpaMongoDB.dto.CustomerDto;

@Service
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private CustomerRepo repo;
	
	@Override
	public String registerCustomer(CustomerDto customerDto) {
		// TODO Auto-generated method stub
		Customer  customer = new Customer();
		BeanUtils.copyProperties(customerDto, customer);
		Customer save = repo.save(customer);
		return "Customer registered with id:"+save.getId();
	}

}
