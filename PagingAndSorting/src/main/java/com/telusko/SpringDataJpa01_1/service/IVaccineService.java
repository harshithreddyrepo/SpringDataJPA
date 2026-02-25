package com.telusko.SpringDataJpa01_1.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.telusko.SpringDataJpa01_1.dao.Vaccine;

public interface IVaccineService {

	public Iterable<Vaccine> getVaccinesSorted(Boolean direction, String... properties);
	
	public Iterable<Vaccine> getVaccinesPage(Integer pgNo, Integer pgSize);
	
}
