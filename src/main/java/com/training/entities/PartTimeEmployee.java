package com.training.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;



@Entity
@DiscriminatorValue("part_time")
public class PartTimeEmployee extends Employee {
	
	
//	 @Id
//	    @GeneratedValue(strategy = GenerationType.IDENTITY)
//		private int partTimeEmployeeId;
	    
	private double hourlyRate;
    private int workingHours;
    
    	public PartTimeEmployee() {
    		
    	}
    	
    		public PartTimeEmployee(double hourlyRate, int workingHours) {
    					super();
    					this.hourlyRate = hourlyRate;
    					this.workingHours = workingHours;
    		}

			public double getHourlyRate() {
				return hourlyRate;
			}

			public void setHourlyRate(double hourlyRate) {
				this.hourlyRate = hourlyRate;
			}

			public int getWorkingHours() {
				return workingHours;
			}

			public void setWorkingHours(int workingHours) {
				this.workingHours = workingHours;
			}

			@Override
			public String toString() {
				return "PartTimeEmployee [hourlyRate=" + hourlyRate + ", workingHours=" + workingHours + "]";
			}
    		
    			
    			
    			

}
