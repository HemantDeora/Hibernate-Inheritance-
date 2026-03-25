package com.training.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("INSTRUCTOR")
public class instructor extends User {
	
	private String subject;
	private double salary;
	
	public instructor() {
		
	}
	
	public instructor(String subject, double salary) {
		this.subject = subject;
		this.salary = salary;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "instructor [subject=" + subject + ", salary=" + salary + "]";
	}
	
	
	
	
	

}
