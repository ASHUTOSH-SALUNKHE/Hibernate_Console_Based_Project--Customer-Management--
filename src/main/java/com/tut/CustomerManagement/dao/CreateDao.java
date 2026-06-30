package com.tut.CustomerManagement.dao;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tut.CustomerManagement.entity.Customer;
import com.tut.CustomerManagement.entity.CustomerInfo;
import com.tut.CustomerManagement.entity.RationCard;
import com.tut.CustomerManagement.entity.Store;
import com.tut.CustomerManagement.util.HibernateUtil;


public class CreateDao {
	
	//one to one relationship
	public void insertCustomer(
	        String firstName,
	        String lastName,
	        String email,
	        String phone,
	        String rationCardNumber,
	        String cardType,
	        String address,
	        int totalMembers) {

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		
	    Transaction tr = session .beginTransaction();

	    Customer customer = new Customer();
	    customer.setFirstName(firstName);
	    customer.setLastName(lastName);
	    customer.setEmail(email);
	    customer.setPhone(phone);
	    
	    
	    RationCard rationCard = new RationCard();
	    rationCard.setRationCardNumber(rationCardNumber);
	    rationCard.setCardType(cardType);
	    rationCard.setAddress(address);
	    rationCard.setTotalMembers(totalMembers);
	    
	    customer.setRationCard(rationCard);
	    

	    session.persist(customer);
	    

	    tr.commit();
	    session .close();
	    

	    System.out.println("Inserted Successfully!");
	}
	
	

	    public void insertCustomerInfo(String productName, int quantity,
	                                   LocalDate purchaseDate, Long customerId , int storeId) {

	    	SessionFactory sf = HibernateUtil.getSessionFactory();
	    	Session session = sf.openSession();
	        Transaction tr = session.beginTransaction();

	        // Fetch the existing customer
	        Customer customer = session.get(Customer.class, customerId);
	        if (customer == null) {
	            System.out.println("Customer not found!");
	            tr.rollback();
	            session.close();
	            sf.close();
	            return;
	        } 
	        
	        //Fetch the existing store
	        Store store = session.get(Store.class, storeId);
	        if (store == null) {
	            System.out.println("Store not found!");
	            tr.rollback();
	            session.close();
	            sf.close();
	            return;
	        } 
	        
	        // Create CustomerInfo object
	        CustomerInfo info = new CustomerInfo();
	        info.setProductName(productName);
	        info.setQuantity(quantity);
	        info.setPurchaseDate(purchaseDate);

	        // Set relationship
	        customer.setInfos(info); // this will store only the customerInfo because cascadeType.All (thats good)
	        info.setCustomer(customer); // this is needed to save forein key id in the customer_id column otherwise it will store null
	        
	        
	        store.setCustomers(customer);
	        customer.setStores(store);
	        
	 
	        // Save CustomerInfo
	        session.persist(customer);

	        tr.commit();
	        session.close();
	        

	        System.out.println("Customer Info Inserted Successfully!");
	    }
	    
	    
	    public void insertStoreInfo(String storeName) {
	    	SessionFactory sf = HibernateUtil.getSessionFactory();
	    	Session session = sf.openSession();
	        Transaction tr = session.beginTransaction();
	        
	        Store store = new Store();
	        store.setStoreName(storeName);
	        
	        session.persist(store);
	        
	        tr.commit();
	        session.close();
	    }
	
	
}
