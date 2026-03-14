package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(CustomerAccount.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        CustomerAccount c = new CustomerAccount();
        c.setName("Gayatri");
        c.setDescription("Premium Customer");
        c.setStatus("Active");
        c.setDate(new Date());

        session.save(c);

        // Update Record
        CustomerAccount c2 = session.get(CustomerAccount.class,1);
        if(c2 != null)
        {
            c2.setName("Updated Name");
            c2.setStatus("Inactive");
            session.update(c2);
        }

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Operations Completed Successfully");
    }
}