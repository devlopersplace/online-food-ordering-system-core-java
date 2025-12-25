/* things to implement id,name,price,category*/
package com.example.ofos.models;

import java.io.Serializable;

//Serializable is used to convert object into byte stream and store it in the database

public class MenuItem implements Serializable{
	//it acts as a key
	private static final long serialVersionUID = 1L; //1 Long
	private final int id;
	private String name;
	private Double price;
	private String category;
	
	public MenuItem(int id, String name, Double price, String category) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.category = category;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public Double getPrice() {
		return price;
	}
	public String getCategory() {
		return category;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	@Override
	public String toString() {
		return String.format("[%d] %s - ₹%.2f (%s)", id,name,price,category);
	}
}
