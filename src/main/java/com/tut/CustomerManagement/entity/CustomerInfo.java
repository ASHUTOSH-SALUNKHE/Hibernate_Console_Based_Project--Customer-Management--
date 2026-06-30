package com.tut.CustomerManagement.entity;



import java.time.LocalDate;

import javax.persistence.*;



@Entity
@Table(name = "customer_info")
public class CustomerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ProductId;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "purchase_date", nullable = false)
    private LocalDate purchaseDate;
    
  
	public Long getProductId() {
		return ProductId;
	}


	public void setProductId(Long productId) {
		ProductId = productId;
	}


	public String getProductName() {
		return productName;
	}


	public void setProductName(String productName) {
		this.productName = productName;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}


	public LocalDate getPurchaseDate() {
		return purchaseDate;
	}


	public void setPurchaseDate(LocalDate purchaseDate) {
		this.purchaseDate = purchaseDate;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}


	@Override
	public String toString() {
		return "CustomerInfo [ProductId=" + ProductId + ", productName=" + productName + ", quantity=" + quantity
				+ ", purchaseDate=" + purchaseDate + ", customer=" + customer + "]";
	}


	@ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Getters and Setters
}