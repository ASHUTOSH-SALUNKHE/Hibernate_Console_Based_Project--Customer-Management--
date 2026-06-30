package com.tut.CustomerManagement.dao;

import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.tut.CustomerManagement.entity.Customer;
import com.tut.CustomerManagement.entity.CustomerInfo;
import com.tut.CustomerManagement.util.HibernateUtil;

public class RetriveDao {

	
	public void singleSearch(int choice, Map<String, Object> params){
		
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		
		switch (choice) {

	    case 1:
	        // Search Customer By ID
	    	String hql = "FROM Customer WHERE customerId = :id";
	    	Query<Customer> query = session.createQuery(hql, Customer.class);
	    	query.setParameter("id", params.get("id"));
	    	Customer customer = query.uniqueResult();
	    	print(customer);
	        break;

	    case 2:
	        // Search Customer By Email
	    	hql = "FROM Customer WHERE email = :email";
	    	query = session.createQuery(hql, Customer.class);
	    	query.setParameter("email", params.get("email"));
	    	customer = query.uniqueResult();
	    	print(customer);
	        break;

	    case 3:
	        // Search Customer By Phone
	    	hql = "FROM Customer WHERE phone = :phone";
	    	query = session.createQuery(hql, Customer.class);
	    	query.setParameter("phone", params.get("phone"));
	    	customer = query.uniqueResult();
	    	print(customer);
	        break;

	    case 4:
	        // Customer + RationCard (JOIN FETCH) //one to one relationship
	    	hql = "FROM Customer WHERE customerId = :id";
	    	query = session.createQuery(hql, Customer.class);
	    	query.setParameter("id", params.get("id"));
	    	customer = query.uniqueResult();
	    	print(customer);
	    	System.out.println(customer.getRationCardDetails());
	        break;

	    case 5:
	        // Customer + Purchased Products
	    	hql = "FROM Customer WHERE customerId = :id";
	    	query = session.createQuery(hql, Customer.class);
	    	query.setParameter("id", params.get("id"));
	    	customer = query.uniqueResult();
	    	print(customer);
	    	customer.getCustomerInfos();
	        break;
		}
	        

		
	}
	
	public void reportSearch(int choice, Map<String, Object> params) {

	    SessionFactory sf = HibernateUtil.getSessionFactory();
	    Session session = sf.openSession();

	    try {

	        switch (choice) {

	        // -------------------------------------------------
	        // 1. Number Of Stores Visited By Each Customer
	        // -------------------------------------------------

	        case 1:

	            String hql1 =
	            "SELECT c.firstName, COUNT(s) " +
	            "FROM Customer c JOIN c.stores s " +
	            "GROUP BY c.customerId, c.firstName";

	            List<Object[]> result1 =
	            session.createQuery(hql1, Object[].class)
	                   .getResultList();

	            for (Object[] row : result1) {

	                System.out.println(
	                        "Customer : " + row[0] +
	                        " | Stores Visited : " + row[1]);
	            }

	            break;

	        // -------------------------------------------------
	        // 2. Total Quantity Purchased By Each Customer
	        // -------------------------------------------------

	        case 2:

	            String hql2 =
	            "SELECT c.firstName, SUM(i.quantity) " +
	            "FROM Customer c JOIN c.infos i " +
	            "GROUP BY c.customerId, c.firstName";

	            List<Object[]> result2 =
	            session.createQuery(hql2, Object[].class)
	                   .getResultList();

	            for (Object[] row : result2) {

	                System.out.println(
	                        "Customer : " + row[0] +
	                        " | Total Quantity : " + row[1]);
	            }

	            break;

	        // -------------------------------------------------
	        // 3. Number Of Customers Visited Each Store
	        // -------------------------------------------------

	        case 3:

	            String hql3 =
	            "SELECT s.storeName, COUNT(c) " +
	            "FROM Store s JOIN s.customers c " +
	            "GROUP BY s.storeId, s.storeName";

	            List<Object[]> result3 =
	            session.createQuery(hql3, Object[].class)
	                   .getResultList();

	            for (Object[] row : result3) {

	                System.out.println(
	                        "Store : " + row[0] +
	                        " | Customers : " + row[1]);
	            }

	            break;

	        // -------------------------------------------------
	        // 4. Customer With Maximum Purchases
	        // -------------------------------------------------

	        case 4:

	            String hql4 =
	            "SELECT c.firstName, COUNT(i) " +
	            "FROM Customer c JOIN c.infos i " +
	            "GROUP BY c.customerId, c.firstName " +
	            "ORDER BY COUNT(i) DESC";

	            List<Object[]> result4 =
	            session.createQuery(hql4, Object[].class)
	                   .setMaxResults(1)
	                   .getResultList();

	            for (Object[] row : result4) {

	                System.out.println(
	                        "Customer : " + row[0] +
	                        " | Purchases : " + row[1]);
	            }

	            break;

	        // -------------------------------------------------
	        // 5. Customers Who Visited More Than N Stores
	        // -------------------------------------------------

	        case 5:

	            String hql5 =
	            "SELECT c.firstName, COUNT(s) " +
	            "FROM Customer c JOIN c.stores s " +
	            "GROUP BY c.customerId, c.firstName " +
	            "HAVING COUNT(s) > :count";

	            List<Object[]> result5 =
	            session.createQuery(hql5, Object[].class)
	                   .setParameter("count", params.get("count"))
	                   .getResultList();

	            for (Object[] row : result5) {

	                System.out.println(
	                        "Customer : " + row[0] +
	                        " | Stores Visited : " + row[1]);
	            }

	            break;

	        default:

	            System.out.println("Invalid Choice");
	        }

	    } finally {

	        session.close();
	    }
	}
	
	public void print(Object obj) {
		System.out.println(obj);
	}
	
	
	
}
