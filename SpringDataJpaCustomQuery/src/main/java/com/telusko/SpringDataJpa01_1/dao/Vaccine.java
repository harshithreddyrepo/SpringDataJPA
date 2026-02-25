package com.telusko.SpringDataJpa01_1.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vaccine {
	static int count=0;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
    private int id;
    private String name;
    private String company;
    @Column(name="vaccineprice")
    private int price;

    // Default constructor
    public Vaccine() {
    	System.out.println(++count+" Vaccine object created by ORM framework");
    }

    // Parameterized constructor
    public Vaccine(int id, String name, String company, int price) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.price = price;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    // toString method

    @Override
    public String toString() {
        return "Vaccine{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", company='" + company + '\'' +
                ", price=" + price +
                '}';
    }
}
