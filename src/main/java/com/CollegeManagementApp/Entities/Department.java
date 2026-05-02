package com.CollegeManagementApp.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="department")
public class Department {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="it is required..!")
	@Column(name="Department",nullable=false)
	private String name;
	
	@NotBlank(message="It is required..!")
	@Column(name="Code",nullable=false)
	private String code;
	
	@NotBlank(message="It is required..!")
	@Column(name="Head",nullable=false)
	private String head;
	
	@Pattern(regexp="^[0-9]{10}$",message="Number Must be 10 digits..!")
	@Column(name="Phone Number",nullable=false)
	private String phoneNumber;

	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Department(Long id, @NotBlank(message = "it is required..!") String name,
			@NotBlank(message = "It is required..!") String code, @NotBlank(message = "It is required..!") String head,
			@Pattern(regexp = "^[0-9]{10}$", message = "Number Must be 10 digits..!") String phoneNumber) {
		super();
		this.id = id;
		this.name = name;
		this.code = code;
		this.head = head;
		this.phoneNumber = phoneNumber;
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

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getHead() {
		return head;
	}

	public void setHead(String head) {
		this.head = head;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	
	
}
