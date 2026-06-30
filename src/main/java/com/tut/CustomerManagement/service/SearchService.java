package com.tut.CustomerManagement.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import com.tut.CustomerManagement.dao.RetriveDao;
import com.tut.CustomerManagement.entity.Customer;

import antlr.collections.List;

public class SearchService {

	public void singleSearchQuery(Scanner sc) {

	    RetriveDao dao = new RetriveDao();

	    while (true) {

	        System.out.println("\n========== Single Search Query ==========");
	        System.out.println("1. Get Customer By ID");
	        System.out.println("2. Get Customer By Email");
	        System.out.println("3. Get Customer By Phone");
	        System.out.println("4. Get Customer With Ration Card");
	        System.out.println("5. Get Customer With Purchased Products");
	        System.out.println("6. Back");

	        System.out.print("Enter Choice : ");

	        int choice = Integer.parseInt(sc.nextLine());

	        if (choice >= 10 || choice < 0)
	            return;

	        Map<String, Object> params = new HashMap<>();

	        switch (choice) {

	        case 1:
	            System.out.print("Enter Customer ID : ");
	            params.put("id", Long.parseLong(sc.nextLine()));
	            break;

	        case 2:
	            System.out.print("Enter Email : ");
	            params.put("email", sc.nextLine());
	            break;

	        case 3:
	            System.out.print("Enter Phone : ");
	            params.put("phone", sc.nextLine());
	            break;

	        case 4:
	            System.out.print("Enter Customer ID : ");
	            params.put("id", Long.parseLong(sc.nextLine()));
	            break;

	        case 5:
	            System.out.print("Enter Customer ID : ");
	            params.put("id", Long.parseLong(sc.nextLine()));
	            break;

	        case 6:
	            return;
	            
	        default:
	            System.out.println("Invalid Choice");
	            continue;
	        }

	        dao.singleSearch(choice, params);
	    }
	    
	}
	    
	    
	public void reportSearchQuery(Scanner sc) {

	        RetriveDao dao = new RetriveDao();

	        while (true) {

	            System.out.println("\n========== Report Queries ==========");
	            System.out.println("1. Number Of Stores Visited By Each Customer");
	            System.out.println("2. Total Quantity Purchased By Each Customer");
	            System.out.println("3. Number Of Customers Visited Each Store");
	            System.out.println("4. Customer With Maximum Purchases");
	            System.out.println("5. Customers Who Visited More Than N Stores");
	            System.out.println("6. Back");

	            System.out.print("Enter Choice : ");

	            int choice = Integer.parseInt(sc.nextLine());

	            if (choice > 6 || choice < 1) {
	                System.out.println("Invalid Choice");
	                continue;
	            }

	            if (choice == 6)
	                return;

	            Map<String, Object> params = new HashMap<>();

	            switch (choice) {

	            case 1:
	                // No input required
	                break;

	            case 2:
	                // No input required
	                break;

	            case 3:
	                // No input required
	                break;

	            case 4:
	                // No input required
	                break;

	            case 5:
	                System.out.print("Enter Minimum Number Of Stores : ");
	                params.put("count", Integer.parseInt(sc.nextLine()));
	                break;
	            }

	            dao.reportSearch(choice, params);
	        }
	}
	
	
	
	
}
