package com.training;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.training.entities.FullTimeEmployee;
import com.training.entities.PartTimeEmployee;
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

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Transaction tx = null;

        try (Session session = sf.openSession()) {

            tx = session.beginTransaction();

            session.persist(femp);
            session.persist(femp2);
            session.persist(pemp);
            session.persist(pemp2);

            tx.commit();
            System.out.println("✅ All data inserted successfully!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}