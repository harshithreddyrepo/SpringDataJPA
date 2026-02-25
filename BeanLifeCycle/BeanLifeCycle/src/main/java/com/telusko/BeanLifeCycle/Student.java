package com.telusko.BeanLifeCycle;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@PropertySource(value = "classpath:application.properties")
public class Student {

	static{
		System.out.println("Student class loaded");
	}
	
	@Value(value = "${Student.info.name}")
	private String name;
	@Value(value = "${Student.info.id}")
	private String id;
	@Value(value = "${Student.info.attendance}")
	private Float attendance;
	
	public Student() {
		System.out.println("==================================");
		System.out.println("Student bean is created");
	}
	
	@PostConstruct
	public void init() {
		System.out.println(" ===================================");
		System.out.println("Method annotated with @PostConstruct is invoked");
	}
	
	public String checkEligibility() {
		if(attendance>=75) {
			return name+" is allowed to write the exam";
		}else {
			return name+" is not allowed to write the exam";
		}
	}
	
	@PreDestroy
	public void destroy() {
		System.out.println("========================================");
		System.out.println("Method annotated with @PreDestroy is invoked");
	}
}
