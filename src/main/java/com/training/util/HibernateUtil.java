package com.training.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.training.config.HibernateConfig;

import com.training.entities.Employee;
import com.training.entities.FullTimeEmployee;
import com.training.entities.PartTimeEmployee;
import com.training.entities.Student;
import com.training.entities.User;
import com.training.entities.instructor;





public class HibernateUtil {
	  private static SessionFactory sessionFactory;

	    static {

	        StandardServiceRegistry registry =
	                new StandardServiceRegistryBuilder()
	                        .applySettings(HibernateConfig.getMySQLProperties())
	                        .build();

	        Metadata metadata =
	                new MetadataSources(registry)
	                    
	                        .addAnnotatedClass(Employee.class)
	                        .addAnnotatedClass(FullTimeEmployee.class)
	                        .addAnnotatedClass(PartTimeEmployee.class)
	                        .addAnnotatedClass(User.class)
	                        .addAnnotatedClass(Student.class)
	                        .addAnnotatedClass(instructor.class)
	                    
	                        
	                        
	                        

	                        .buildMetadata();

	        sessionFactory = metadata.buildSessionFactory();
	    }

	    public static SessionFactory getSessionFactory() {
	        return sessionFactory;
	    }
}
