package com.training.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User {
	
	private String course;
	
	private int yearOfEnrollment;

	public Student() {
		
	}

	public Student(String course, int yearOfEnrollment) {
		this.course = course;
		this.yearOfEnrollment = yearOfEnrollment;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getYearOfEnrollment() {
		return yearOfEnrollment;
	}

	public void setYearOfEnrollment(int yearOfEnrollment) {
		this.yearOfEnrollment = yearOfEnrollment;
	}

	@Override
	public String toString() {
		return "Student [course=" + course + ", yearOfEnrollment=" + yearOfEnrollment + "]";
	}
	
	

}
