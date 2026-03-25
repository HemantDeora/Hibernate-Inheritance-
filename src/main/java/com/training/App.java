package com.training;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.training.entities.FullTimeEmployee;
import com.training.entities.PartTimeEmployee;
import com.training.entities.Student;
import com.training.entities.instructor;
import com.training.util.HibernateUtil;

public class App {
    public static void main(String[] args) {

        // ✅ Full Time 1
        FullTimeEmployee femp = new FullTimeEmployee();
        femp.setName("Hemant");
        femp.setEmail("hemant@deora321");
        femp.setmobileNo(7878692081L);
        femp.setBonus(2000);
        femp.setSalary(50000);

        // ✅ Full Time 2
        FullTimeEmployee femp2 = new FullTimeEmployee();
        femp2.setName("Suresh");  
        femp2.setEmail("suresh@deora321");
        femp2.setmobileNo(7878592081L);
        femp2.setBonus(3000);
        femp2.setSalary(52000);

        // ✅ Part Time 1
        PartTimeEmployee pemp = new PartTimeEmployee();
        pemp.setName("Ramesh");
        pemp.setEmail("ramesh@deora321");
        pemp.setmobileNo(7879692081L);
        pemp.setHourlyRate(2000);
        pemp.setWorkingHours(8);

        // ✅ Part Time 2
        PartTimeEmployee pemp2 = new PartTimeEmployee();
        pemp2.setName("Ankit");   
        pemp2.setEmail("ankit@deora321");
        pemp2.setmobileNo(787995081L);
        pemp2.setHourlyRate(2000);
        pemp2.setWorkingHours(6);
        
        
        
       // Joined Table Inheritance for Student and Instructor
        
        Student stu = new Student();
        stu.setName("Rohit");
        stu.setEmail("rohit@deora321");
        stu.setMobileNo(7879692081L);
        stu.setCourse("JavaFd");
        stu.setYearOfEnrollment(2025);
        
        Student stu2 = new Student();
        stu2.setName("naveen");
        stu2.setEmail("naveen@321");
        stu2.setMobileNo(7859692081L);
        stu2.setCourse("pythonFd");
        stu2.setYearOfEnrollment(2025);
        
        
        instructor inst = new instructor();
        inst.setName("Priya");
        inst.setEmail("priya@deora321");
        inst.setMobileNo(7879692081L);
        inst.setSubject("Java");
        inst.setSalary(60000);
        
        instructor inst2 = new instructor();
        inst2.setName("Tushar");
        inst2.setEmail("Tushar@321");
        inst2.setMobileNo(7879753081L);
        inst2.setSubject("python");
        inst2.setSalary(60000);
        

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Transaction tx = null;

        try (Session session = sf.openSession()) {

            tx = session.beginTransaction();

            session.persist(femp);
            session.persist(femp2);
            session.persist(pemp);
            session.persist(pemp2);
            
            session.persist(stu);
            session.persist(stu2);
            session.persist(inst);
            session.persist(inst2);

            tx.commit();
            System.out.println("✅ All data inserted successfully!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}