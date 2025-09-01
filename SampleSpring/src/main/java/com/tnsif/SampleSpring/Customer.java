package com.tnsif.SampleSpring;

public class Customer {

	private String getName() {
		return name;
	}


	private void setName(String name) {
		this.name = name;
	}


	private String getCity() {
		return city;
	}


	private void setCity(String city) {
		this.city = city;
	}


	private void setId(int id) {
		this.id = id;
	}


	private int id;
	private String name;
	private String city;
	
	
	private int getId() {
		return id;
	}

}
