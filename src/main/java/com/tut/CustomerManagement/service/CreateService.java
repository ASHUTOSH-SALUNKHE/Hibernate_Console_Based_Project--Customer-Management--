package com.tut.CustomerManagement.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.tut.CustomerManagement.dao.CreateDao;
import com.tut.CustomerManagement.entity.Store;

public class CreateService {

	public void insertCustomer(Scanner sc) {

	    // Customer Details
	    System.out.print("Enter First Name: ");
	    String firstName = sc.nextLine();

	    System.out.print("Enter Last Name: ");
	    String lastName = sc.nextLine();

	    System.out.print("Enter Email: ");
	    String email = sc.nextLine();

	    System.out.print("Enter Phone: ");
	    String phone = sc.nextLine();

	    // Ration Card Details
	    System.out.println("\n----- Enter Ration Card Details -----");

	    System.out.print("Enter Ration Card Number: ");
	    String rationCardNumber = sc.nextLine();

	    System.out.print("Enter Card Type: ");
	    String cardType = sc.nextLine();

	    System.out.print("Enter Address: ");
	    String address = sc.nextLine();

	    System.out.print("Enter Total Members: ");
	    int totalMembers = Integer.parseInt(sc.nextLine());

	    // Display Details
	    System.out.println("\nCustomer Details:");
	    System.out.println("Name: " + firstName + " " + lastName);
	    System.out.println("Email: " + email);
	    System.out.println("Phone: " + phone);

	    System.out.println("\nRation Card Details:");
	    System.out.println("Ration Card Number: " + rationCardNumber);
	    System.out.println("Card Type: " + cardType);
	    System.out.println("Address: " + address);
	    System.out.println("Total Members: " + totalMembers);

	    CreateDao cd = new CreateDao();
	    cd.insertCustomer(
	            firstName,
	            lastName,
	            email,
	            phone,
	            rationCardNumber,
	            cardType,
	            address,
	            totalMembers
	    );
	}
	
	
	public void insertCustomerInfo(Scanner sc) {
	
		    System.out.print("Enter Product Name: ");
		    String productName = sc.nextLine();

		    System.out.print("Enter Quantity: ");
		    int quantity = sc.nextInt();
		    sc.nextLine(); // Consume the leftover newline
		    
		    System.out.print("Enter Store ID: ");
		    int storeId = sc.nextInt();
		    
		    System.out.print("Enter Customer ID: ");
		    Long customerId = sc.nextLong();
		    
		    LocalDate purchaseDate = LocalDate.now();
		    
		    CreateDao cd = new CreateDao();
		    cd.insertCustomerInfo(productName, quantity, purchaseDate, customerId , storeId);
	}
	
	public void insertStore(Scanner sc) {
		

	    System.out.print("Enter Store Name: ");
	    String storeName = sc.nextLine();

	    CreateDao cd = new CreateDao();
	    cd.insertStoreInfo(storeName);

	    System.out.println("\nStore Details:");
	    System.out.println("Store Name : " +storeName);
	    
	}
}
