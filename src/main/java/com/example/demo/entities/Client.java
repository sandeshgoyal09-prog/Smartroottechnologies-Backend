package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clients")
public class Client {
	@Id
	private String id;
	@Column(name = "fullname")
	private String fullName;
	@Column(name = "email")
	private String email;
	@Column(name = "phonenumber")
	private String phoneNumber;
	@Column(name = "companyname")
	private String companyName;
	@Column(name = "serviceofinterest")
	private String serviceOfInterest;
	@Column(name = "requirements")
	private String requirements;

	// getters and setters
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getServiceOfInterest() {
		return serviceOfInterest;
	}

	public void setServiceOfInterest(String serviceOfInterest) {
		this.serviceOfInterest = serviceOfInterest;
	}

	public String getRequirements() {
		return requirements;
	}

	public void setRequirements(String requirements) {
		this.requirements = requirements;
	}

	// default constructor
	public Client(String id, String fullName, String email, String phoneNumber, String companyName,
			String serviceOfInterest, String requirements) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.companyName = companyName;
		this.serviceOfInterest = serviceOfInterest;
		this.requirements = requirements;
	}

	// empty constructor
	public Client() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Client [id=" + id + ", fullName=" + fullName + ", email=" + email + ", phoneNumber=" + phoneNumber
				+ ", companyName=" + companyName + ", serviceOfInterest=" + serviceOfInterest + ", requirements="
				+ requirements + "]";
	}
}
