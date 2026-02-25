package com.telusko.SpringDataJpa01_1.Service;

import java.util.List;

import com.telusko.SpringDataJpa01_1.dao.Vaccine;
import com.telusko.SpringDataJpa01_1.view.ResultView1;
import com.telusko.SpringDataJpa01_1.view.View;

public interface IVaccineService {

	public List<String[]> fetchAvailableVaccines(Integer minPrice, Integer maxPrice );
	public int updateVaccineCost(int newPrice, String vaccineName);
	
	public List<Vaccine> fetchByPriceBetween(Integer minPrice, Integer maxPrice);
	
	// Static Projection
	List<ResultView1> fetchByPriceLessThan(Integer price);
	
	// Dynamic Projection
	 <T extends View> List<T> fetchByPriceGreaterThan(Integer price, Class<T> view);
}
