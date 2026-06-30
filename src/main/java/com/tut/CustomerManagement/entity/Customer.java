package com.tut.CustomerManagement.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;


@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "phone", nullable = false, unique = true, length = 15)
    private String phone;
    
    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private RationCard rationCard;
    
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
	private List<CustomerInfo> infos = new ArrayList<>();
    
    
    @ManyToMany(cascade = {
    	    CascadeType.PERSIST,
    	    CascadeType.MERGE
    	})
    @JoinTable(
        name = "customer_store",
        joinColumns = @JoinColumn(name = "customer_id"),
        inverseJoinColumns = @JoinColumn(name = "store_id")
    )
    private List<Store> stores = new ArrayList<>();
    
    
    public List<Store> getStores() {
		return stores;
	}

	public void setStores(Store stores) {
		this.stores.add(stores);
	}

	public void setInfos(List<CustomerInfo> infos) {
		this.infos = infos;
	}

	public RationCard getRationCard() {
		return rationCard;
	}

	public void setRationCard(RationCard rationCard) {
		this.rationCard = rationCard;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", firstName=" + firstName + ", lastName=" + lastName + ", email="
				+ email + ", phone=" + phone + "]";
	}
	
	public String getRationCardDetails() {
		return "RationCard [rationCardId=" + rationCard.getRationCardId() + ", rationCardNumber=" + rationCard.getRationCardNumber() + ", cardType="
				+ rationCard.getCardType() + ", address=" + rationCard.getAddress() + ", totalMembers=" + rationCard.getTotalMembers() + "]";
	}
	
	public void getCustomerInfos() {
		
		for(CustomerInfo ci : infos) {
			System.out.println(ci);
		}
	}
	

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	

	public List<CustomerInfo> getInfos() {
		return infos;
	}

	public void setInfos(CustomerInfo infos) {
		this.infos.add(infos);
	}

  
}
