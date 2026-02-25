package com.telusko.SpringDataJpa01_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.SpringDataJpa01_1.dao.Repo;

@SpringBootApplication
public class SpringDataJpa011Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa011Application.class, args);
		Repo repo = container.getBean(Repo.class);
		System.out.println("Implementation for the interface is given by:"+repo.getClass().getName());
		/*
		   Here are the primary methods defined in the PagingAndSortingRepository interface:
		   
		  I. Methods:
		  
		   1.findAll(Sort sort): Returns all entities sorted by the specific 
             (e.g., "sort by last name in ascending order").

           2.findAll(Pageable pageable): Returns a "Page" of entities. This method
             allows you to request a specific subset (e.g., "give me the 3rd page, 
             where each page has 20 items") and can also include sorting instructions.
             
         II.Return Types:
         
          1.List<T>	Just the data items.
          
          2.Page<T>	The data items PLUS metadata: totalElements, totalPages, isFirst, isLast, and hasNext.
          
        III.Example usage:
        
          1.Sorting:
            // Sort by name, then by email descending
            Sort sort = Sort.by("name").ascending().and(Sort.by("email").descending());
            Iterable<User> users = userRepository.findAll(sort);
            
         2.Paging:
          // Get page 0 (the first page) with 10 items per page
          Pageable pageRequest = PageRequest.of(0, 10, Sort.by("name"));
          Page<User> userPage = userRepository.findAll(pageRequest);

          long totalUsers = userPage.getTotalElements(); // Get total count in DB
          List<User> content = userPage.getContent();    // Get just the 10 users for this page
            
		 */
		
	}

}
