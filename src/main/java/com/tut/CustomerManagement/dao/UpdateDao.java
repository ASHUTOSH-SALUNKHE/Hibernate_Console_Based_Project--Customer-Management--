package com.tut.CustomerManagement.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tut.CustomerManagement.entity.Customer;

public class UpdateDao {
	
	
	public void update(long id, String name) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Customer.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tr = session.beginTransaction();

        Customer customer = session.get(Customer.class, id);

        if (customer != null) {
            customer.setFirstName(name);   // or setName(name), depending on your entity
            System.out.println("Customer updated successfully.");
        } else {
            System.out.println("Customer not found.");
        }

        tr.commit();

        session.close();
        sf.close();
    }
	
	
}
