package com.klu.beans;

public class Address {
	private String hno;
	private String stname;
	private String city;
	private String state;
	//define setters getters
	public String getHno() {
		return hno;
	}
	public void setHno(String hno) {
		this.hno = hno;
	}
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	
	public void displayAddressDetails() {
		System.out.println("House no.5m "+hno);
		System.out.println("Street "+stname);
		System.out.println("City "+city);
		System.out.println(state+" State");
	}

}
