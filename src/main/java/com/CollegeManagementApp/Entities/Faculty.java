package com.CollegeManagementApp.Entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="faculty")
public class Faculty {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	                      
	@Column(name="Name",nullable=false)
	private String name;

	@Pattern(regexp="^[0-9]{10}$",message="number must be 10 digits")
	@Column(name="Phone Number")
	private String phoneNumber;
	
	@Column(name="Address",nullable=false)
	private String address;
	
//	@Email(message="Invalid Email..!")
//	@Column(name="EmainAddress")
//	private String emailAddress;
//	
	@OneToOne
	@JoinColumn(name="user_id")
	private User user;
	
//	@OneToMany(mappedBy="faculty")
//	private List<Subject> subject;
	
	@ManyToOne
	@JoinColumn(name="dept_id ")
	private Department department;

	public Faculty() {
		super();
		// TODO Auto-generated constructor stub
	}
           
	
	public Faculty(Long id, String name,
			@Pattern(regexp = "^[0-9]{10}$", message = "number must be 10 digits") String phoneNumber, String address,
			User user,  Department department) {
		super();
		this.id = id;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.user = user;
		//this.subject = subject;
		this.department = department;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	

	
}
