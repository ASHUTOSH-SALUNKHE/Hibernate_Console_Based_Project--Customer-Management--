package com.tut.CustomerManagement.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.tut.CustomerManagement.entity.Customer;
import com.tut.CustomerManagement.entity.CustomerInfo;

public class HibernateUtil {
	
	private static final SessionFactory sessionFactory;

    static {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Customer.class);
        cfg.addAnnotatedClass(CustomerInfo.class);

        sessionFactory = cfg.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        sessionFactory.close();
    }
}
