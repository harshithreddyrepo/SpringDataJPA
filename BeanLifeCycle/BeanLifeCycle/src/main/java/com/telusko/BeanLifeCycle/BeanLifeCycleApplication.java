package com.telusko.BeanLifeCycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BeanLifeCycleApplication {

	public static void main(String[] args) {
		System.out.println("Spring container started!");
		ConfigurableApplicationContext container = SpringApplication.run(BeanLifeCycleApplication.class, args);
//		Student bean = container.getBean(Student.class);
//		String report=bean.checkEligibility();
//		System.out.println(report);
//		container.close();
//		System.out.println("=============================");
//		System.out.println("Spring container closed.");
		
	}

}
