package com.klef.fsd.exam;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.klu.fsad.exam.Supplier;

import java.util.Date;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Supplier.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        // Insert Operation
        Supplier s = new Supplier();
        s.setName("ABC Traders");
        s.setDescription("Electronics Supplier");
        s.setDate(new Date());
        s.setStatus("Active");

        session.persist(s);
        System.out.println("Supplier Inserted");

        // Update Operation
        int sid = s.getId();   // Auto generated ID

        Supplier s2 = session.find(Supplier.class, sid);
        s2.setName("ABC Electronics");
        s2.setStatus("Inactive");

        System.out.println("Supplier Updated");

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}
