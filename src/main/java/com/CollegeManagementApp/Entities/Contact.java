package com.CollegeManagementApp.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;

@Entity
public class Contact {

	@Id
	private Long id;
	
	@Column(unique=true)
	private String phoneNumber;
	
	@Email(message="Invalid Email..")
	private String emailAddress;

	public Contact() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Contact(Long id, String phoneNumber, @Email(message = "Invalid Email..") String emailAddress) {
		super();
		this.id = id;
		this.phoneNumber = phoneNumber;
		this.emailAddress = emailAddress;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	
	
	
}
