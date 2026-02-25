package com.telusko.SpringDataJpa01_1.dao;

import org.springframework.data.repository.PagingAndSortingRepository;

public interface VaccineRepo extends PagingAndSortingRepository<Vaccine, Integer> {

	
	
}
