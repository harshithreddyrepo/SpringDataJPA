package com.telsuko.ExploreJpaRepository;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telsuko.ExploreJpaRepository.dao.Product;
import com.telsuko.ExploreJpaRepository.service.ProductService;

@SpringBootApplication
public class ExploreJpaRepositoryApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(ExploreJpaRepositoryApplication.class, args);
		ProductService productService = container.getBean(ProductService.class);
		List<Product> productsByExample = productService.findProductsByExample("Nike", "Black");
		productsByExample.stream().forEach(a->System.out.println(a));
		
	}

}
