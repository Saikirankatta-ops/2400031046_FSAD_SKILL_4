package com.klu.beans;

public class Course {
	//dependencies
	private String cid;
	private String cname;
	//define setters getters
	public String getCid() {
		return cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	//additional method to display course details	
	public void displayCourseDetails() {
		System.out.println("Course ID: "+cid);
		System.out.println("Course Name: "+cname);
	}
}
