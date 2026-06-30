package com.tut.CustomerManagement.service;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tut.CustomerManagement.dao.UpdateDao;
import com.tut.CustomerManagement.entity.Customer;
import com.tut.CustomerManagement.entity.CustomerInfo;
import com.tut.CustomerManagement.entity.RationCard;
import com.tut.CustomerManagement.util.HibernateUtil;

public class UpdateService {

	public void update(Scanner sc) {
		
		    
		    SessionFactory sf = HibernateUtil.getSessionFactory();
			Session session = sf.openSession();
			Transaction tx = session.beginTransaction();
			
			
		    System.out.print("Enter Customer ID: ");
		    Long id = Long.parseLong(sc.nextLine());

		    Customer customer = session.get(Customer.class, id);

		    if (customer == null) {
		        System.out.println("Customer not found.");
		        session.close();
		        return;
		    }

		    // -------- Customer --------

		    System.out.println("\nLeave field empty if you don't want to update it.");

		    System.out.print("First Name (" + customer.getFirstName() + "): ");
		    String input = sc.nextLine();
		    if (!input.trim().isEmpty())
		        customer.setFirstName(input);

		    System.out.print("Last Name (" + customer.getLastName() + "): ");
		    input = sc.nextLine();
		    if (!input.trim().isEmpty())
		        customer.setLastName(input);

		    System.out.print("Email (" + customer.getEmail() + "): ");
		    input = sc.nextLine();
		    if (!input.trim().isEmpty())
		        customer.setEmail(input);

		    System.out.print("Phone (" + customer.getPhone() + "): ");
		    input = sc.nextLine();
		    if (!input.trim().isEmpty())
		        customer.setPhone(input);

		    
		    // -------- RationCard --------
		    RationCard rationCard = customer.getRationCard();

		    if (rationCard != null) {

		        System.out.print("Ration Card Number (" + rationCard.getRationCardNumber() + "): ");
		        input = sc.nextLine();
		        if (!input.trim().isEmpty())
		            rationCard.setRationCardNumber(input);

		        System.out.print("Card Type (" + rationCard.getCardType() + "): ");
		        input = sc.nextLine();
		        if (!input.trim().isEmpty())
		            rationCard.setCardType(input);

		        System.out.print("Address (" + rationCard.getAddress() + "): ");
		        input = sc.nextLine();
		        if (!input.trim().isEmpty())
		            rationCard.setAddress(input);

		        System.out.print("Total Members (" + rationCard.getTotalMembers() + "): ");
		        input = sc.nextLine();
		        if (!input.trim().isEmpty())
		            rationCard.setTotalMembers(Integer.parseInt(input));

		    } else {
		        System.out.println("No ration card assigned to this customer.");
		    }

		    
		    //why not need to use persist ? => "It's because we fetched it using session.get() (or another Hibernate loading method), which executed a SELECT and made the object persistent. Since the object is now managed by the Session, Hibernate automatically saves any changes during commit()."
		    tx.commit();
		    session.close();

		    System.out.println("Record Updated Successfully.");
		}
	   
	
}
