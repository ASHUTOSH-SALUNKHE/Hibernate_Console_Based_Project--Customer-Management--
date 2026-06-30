package com.tut.CustomerManagement.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;



@Entity
@Table(name = "store")
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int storeId;

    private String storeName;

    public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public List<Customer> getCustomers() {
		return customers;
	}

	public void setCustomers(Customer customer) {
		this.customers.add(customer);
	}

	@ManyToMany(mappedBy = "stores")
    private List<Customer> customers = new ArrayList<>();

    // getters and setters
}
