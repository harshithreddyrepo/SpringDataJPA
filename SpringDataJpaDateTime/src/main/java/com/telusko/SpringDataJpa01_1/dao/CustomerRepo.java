package com.telusko.SpringDataJpa01_1.dao;

import org.springframework.data.repository.CrudRepository;

public interface CustomerRepo extends CrudRepository<CustomerInfo, Integer> {

}
