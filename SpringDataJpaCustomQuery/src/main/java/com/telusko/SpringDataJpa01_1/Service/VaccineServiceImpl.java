package com.telusko.SpringDataJpa01_1.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.SpringDataJpa01_1.dao.Repo;
import com.telusko.SpringDataJpa01_1.dao.Vaccine;
import com.telusko.SpringDataJpa01_1.view.ResultView1;
import com.telusko.SpringDataJpa01_1.view.View;

@Service
public class VaccineServiceImpl implements IVaccineService {

	@Autowired
	private Repo repo;
	
	@Override
	public List<String[]> fetchAvailableVaccines(Integer minPrice, Integer maxPrice) {
		
		List<String[]> availableVaccines = repo.getAvailableVaccines(minPrice, maxPrice);
		
		return availableVaccines;
	}

	@Override
	public int updateVaccineCost(int newPrice, String vaccineName) {
		
		return repo.updateVaccinePrice(newPrice, vaccineName);
	}

	@Override
	public List<Vaccine> fetchByPriceBetween(Integer minPrice, Integer maxPrice) {
		
		return repo.findByPriceBetween(minPrice, maxPrice);
	}

	@Override
	public List<ResultView1> fetchByPriceLessThan(Integer price) {
		List<ResultView1> byPriceLessThan = repo.findByPriceLessThan(price);
		return byPriceLessThan;
	}

	@Override
	public <T extends View> List<T> fetchByPriceGreaterThan(Integer price, Class<T> view) {
		return repo.findByPriceGreaterThan(price, view);
	}

}
