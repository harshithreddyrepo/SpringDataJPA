package com.telusko.SpringDataJpa01_1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

import com.telusko.SpringDataJpa01_1.dao.Vaccine;
import com.telusko.SpringDataJpa01_1.dao.VaccineRepo;

public class VaccineService implements IVaccineService{

	@Autowired
	private VaccineRepo repo;

	@Override
	public Iterable<Vaccine> getVaccinesSorted(Boolean direction, String... properties) {
		Sort sort = Sort.by(direction?Direction.ASC:Direction.DESC, properties);
		Iterable<Vaccine> vaccines = repo.findAll(sort);
		return vaccines;
	}

	@Override
	public Iterable<Vaccine> getVaccinesPage(Integer pgNo, Integer pgSize) {
		PageRequest pageable = PageRequest.of(pgNo, pgSize);
		Page<Vaccine> page = repo.findAll(pageable);
		List<Vaccine> content = page.getContent();
		return content;
	}
}
