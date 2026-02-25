package com.telsuko.ExploreJpaRepository.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.telsuko.ExploreJpaRepository.dao.Product;
import com.telsuko.ExploreJpaRepository.dao.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> findProductsByExample(String brand, String color) {
        // 1. Create the "Probe" (The example object)
        Product probe = new Product();
        probe.setBrand(brand); // e.g., "Nike"
        probe.setColor(color); // e.g., "Black"

        // 2. Define the Matcher (Optional: makes search more flexible)
        // Here we tell JPA to ignore null fields and match exactly
        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreNullValues();

        // 3. Wrap them in an Example object
         Example<Product> example = Example.of(probe, matcher);
         
        Sort sortByPrice = Sort.by("price").ascending();

        // 4. Execute the search
        return productRepository.findAll(example, sortByPrice);
    }
}
