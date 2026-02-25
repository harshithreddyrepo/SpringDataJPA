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
		  Here are the primary methods defined in the CrudRepository interface:
		  
		  I.Save (Create & Update)
		  
          =>Spring Data JDBC determines whether to "insert" or "update" based on whether
             the entity's @Id field is null or not.
             
            1.save(S entity): Saves a single entity. Returns the saved entity (often with
             the generated ID populated).

            2.saveAll(Iterable<S> entities): Saves all given entities in a batch.
            
         II.Retrieval (Read)
         
          =>These methods allow you to fetch data based on the primary key or retrieve the entire table.

            1.findById(ID id): Retrieves an entity by its ID. It returns an Optional<T>,
             which is great for avoiding NullPointerException.

            2.existsById(ID id): Returns a boolean indicating whether an entity with the given ID exists.

            3.findAll(): Returns all instances of the type.

            4.findAllById(Iterable<ID> ids): Returns all instances of the type that match the provided IDs.

            5.count(): Returns the total number of entities (rows) available.
            
        III.Deletion (Delete)
        
          =>These methods remove records from the database.

          1.deleteById(ID id): Deletes the entity with the given ID.

          2.delete(T entity): Deletes a specific entity.

          3.deleteAllById(Iterable<? extends ID> ids): Deletes all instances with the given IDs.

          4.deleteAll(Iterable<? extends T> entities): Deletes the given entities.

          5.deleteAll(): Deletes all entities managed by the repository (effectively clears the table).
		 */
	}

}
