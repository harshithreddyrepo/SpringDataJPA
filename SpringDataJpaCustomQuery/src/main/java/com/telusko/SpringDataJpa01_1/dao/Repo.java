package com.telusko.SpringDataJpa01_1.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.telusko.SpringDataJpa01_1.view.ResultView1;
import com.telusko.SpringDataJpa01_1.view.View;

@Repository
public interface Repo extends JpaRepository<Vaccine, Integer> {
  
	@Query("SELECT name, company FROM Vaccine WHERE price BETWEEN :minPrice AND :maxPrice")
	public List<String[]> getAvailableVaccines(Integer minPrice, Integer maxPrice );
	
	public List<Vaccine> findByPriceBetween(Integer minPrice, Integer maxPrice);
	
	// Static Projection
	public List<ResultView1> findByPriceLessThan(Integer price);
	
	// Dynamic Projection
	public <T extends View> List<T> findByPriceGreaterThan(Integer price, Class<T> view);
	
	// @Query(value="UPDATE Vaccine SET vaccineprice=? WHERE name=?", nativeQuery=true) // SQL query
	@Query("UPDATE Vaccine SET price=:price WHERE name=:name")
	@Transactional
	@Modifying
	public int updateVaccinePrice(@Param("price")int newPrice, @Param("name")String vaccineName);
	
	
	
}
