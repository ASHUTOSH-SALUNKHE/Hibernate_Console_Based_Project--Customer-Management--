package com.tut.CustomerManagement.service;

import java.util.Scanner;

import com.tut.CustomerManagement.dao.DeleteDao;

public class DeleteService {
	
		public void deleteCustomer(Scanner sc) {

	        

	        System.out.print("Enter Customer ID to delete: ");
	        long id = sc.nextInt();

	        DeleteDao dao = new DeleteDao();
	        dao.deleteRecord(id);
	    }
		
		
	
}
