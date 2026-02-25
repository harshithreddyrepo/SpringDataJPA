package com.telusko.SpringDataJpaMongoDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.SpringDataJpaMongoDB.IdGenerator.IdGenerator;
import com.telusko.SpringDataJpaMongoDB.dto.CustomerDto;
import com.telusko.SpringDataJpaMongoDB.service.CustomerServiceImpl;

@SpringBootApplication
public class SpringDataJpaMongoDbApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpaMongoDbApplication.class, args);
		CustomerServiceImpl bean = container.getBean(CustomerServiceImpl.class);
		CustomerDto customer = new CustomerDto(140,"Hardik","Mumbai");
		String status = bean.registerCustomer(customer);
		System.out.println(status);
	}

}
