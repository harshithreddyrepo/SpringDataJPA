package com.telusko.SpringDataJpa01_1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.SpringDataJpa01_1.Service.CustomerServiceImpl;
import com.telusko.SpringDataJpa01_1.dao.CustomerInfo;


@SpringBootApplication
public class SpringDataJpa011Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa011Application.class, args);
		CustomerServiceImpl bean = container.getBean(CustomerServiceImpl.class);
		
		//CustomerInfo customer1=new CustomerInfo("Deva", LocalDateTime.of(2000, 03, 29, 14, 05), LocalTime.now(), LocalDate.now());
		//CustomerInfo customer2=new CustomerInfo("Surya", LocalDateTime.of(2001, 07, 18, 10, 25), LocalTime.now(), LocalDate.now());
		//String registerCustomerInfo = bean.registerCustomerInfo(customer1);
		//System.out.println(registerCustomerInfo);
		
		bean.fetchAllCustomerDetails().forEach(x->System.out.println(x));
		
		
		
	}

}
