package com.telusko.SpringDataJpa01_1;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.SpringDataJpa01_1.Service.VaccineServiceImpl;
import com.telusko.SpringDataJpa01_1.dao.Repo;
import com.telusko.SpringDataJpa01_1.dao.Vaccine;
import com.telusko.SpringDataJpa01_1.view.ResultView1;
import com.telusko.SpringDataJpa01_1.view.ResultView2;
import com.telusko.SpringDataJpa01_1.view.ResultView3;
import com.telusko.SpringDataJpa01_1.view.View;

@SpringBootApplication
public class SpringDataJpaCustomQueryApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpaCustomQueryApplication.class, args);
		
		VaccineServiceImpl bean = container.getBean(VaccineServiceImpl.class);
//		List<String[]> availableVaccines = bean.fetchAvailableVaccines(500, 800);
//		for(String[] details:availableVaccines) {
//			System.out.println(details[0]+":"+details[1]);
//		}
		
//		availableVaccines.stream().forEach(v->System.out.println(v[0]+":"+v[1]));
//		
//		int rowsEffected=bean.updateVaccineCost(550,"Covaxin");
//		System.out.println(rowsEffected+" rows updated");
		
//		List<Vaccine> vaccines = bean.fetchByPriceBetween(500, 1000);
//		vaccines.stream().forEach(v->System.out.println(v));
		
		// Static Projection -> The view is Fixed at the compile time itself (low flexibility). 
//		List<ResultView> vaccines = bean.fetchByPriceLessThan(700);
//		vaccines.stream().forEach(v->System.out.println(v.getName()+" : "+v.getCompany()));
		
		// Dynamic Projection -> The view is decided at the run time (high flexibility).
		List<ResultView3> vaccineView3 = bean.fetchByPriceGreaterThan(500, ResultView3.class);
		System.out.println("Client A Requested for view 3:");
		vaccineView3.stream().forEach(v3->System.out.println(v3.getId()+" : "+v3.getName()));
		
		System.out.println("======================================");
		
		List<ResultView2> vaccineView2 = bean.fetchByPriceGreaterThan(500, ResultView2.class);
		System.out.println("Client B Requested for view 2:");
		vaccineView2.stream().forEach(v2->System.out.println(v2.getId()+" : "+v2.getPrice()));
		
		

	}

}
