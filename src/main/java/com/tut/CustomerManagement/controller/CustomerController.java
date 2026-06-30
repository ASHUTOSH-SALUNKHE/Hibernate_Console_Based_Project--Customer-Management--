package com.tut.CustomerManagement.controller;

import java.util.Scanner;

import javax.xml.ws.Service;

import org.hibernate.SessionFactory;

import com.tut.CustomerManagement.service.CreateService;
import com.tut.CustomerManagement.service.DeleteService;
import com.tut.CustomerManagement.service.SearchService;
import com.tut.CustomerManagement.service.UpdateService;
import com.tut.CustomerManagement.util.HibernateUtil;

class CustomerController{
	
	//CRUD OPERATIONS 
	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    while (true) {

	        System.out.println("\n===== Customer Management System =====");
	        System.out.println("1. Create New Customer");
	        System.out.println("2. Add Customer Information");
	        System.out.println("3. Create New Store");
	        System.out.println("4. Updating Customer Information");
	        System.out.println("5. For Single Search Query");
	        System.out.println("6. For Multiple Search Query");
	        System.out.println("7. Delete Customer Permanantly");
	        System.out.println("8. Exit");
	        System.out.print("Enter your choice: ");

	        int option = sc.nextInt();
	        sc.nextLine(); // Consume newline

	        switch (option) {

	        case 1: //for creating new User
	            CreateService createService1 = new CreateService();
	            createService1.insertCustomer(sc);
	            break;

	        case 2: // for creating new existing customer information (one to many)
	            CreateService createService2 = new CreateService();
	            createService2.insertCustomerInfo(sc);
	            break;
	            
	        case 3: // for creating new store
	        	CreateService createService3 = new CreateService();
	        	createService3.insertStore(sc);
	            break;

	        case 4:
	        	UpdateService updateService = new UpdateService();
	        	updateService.update(sc);
	        	break;

	        case 5:
	        	SearchService searchService = new SearchService();
	        	searchService.singleSearchQuery(sc);
	        	break;
	        	
	        case 6:
	        	SearchService searchService1 = new SearchService();
	        	searchService1.reportSearchQuery(sc);
	        	break;
	        	
	        case 7:
	        	DeleteService deleteService = new DeleteService();
	        	deleteService.deleteCustomer(sc);
	        	break;
	        	
	        case 8:
	            System.out.println("Thank you for using the application.");
	            sc.close();
	            
	            SessionFactory sf = HibernateUtil.getSessionFactory();
			    sf.close();
			    
	            return; // Exit the program

	        default:
	            System.out.println("Invalid choice! Please try again.");
	        }
	        
	        
		    
	    }
	    
	   
	}
}