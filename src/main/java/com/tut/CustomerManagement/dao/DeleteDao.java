package com.tut.CustomerManagement.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tut.CustomerManagement.entity.Customer;
import com.tut.CustomerManagement.util.HibernateUtil;

public class DeleteDao {

	
	public void deleteRecord(long id) {

		

		    SessionFactory sf = HibernateUtil.getSessionFactory();
		    Session session = sf.openSession();
		    Transaction tx = null;

		    try {

		        tx = session.beginTransaction();

		        Customer customer = session.get(Customer.class, id);

		        if (customer == null) {
		            System.out.println("Customer not found.");
		            return;
		        }

		        session.remove(customer);

		        tx.commit();

		        System.out.println("Customer deleted successfully.");

		    } catch (Exception e) {

		        if (tx != null)
		            tx.rollback();

		        e.printStackTrace();

		    } finally {

		        session.close();
		    }
		
    }
}
