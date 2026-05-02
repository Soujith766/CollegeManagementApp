package com.CollegeManagementApp.DTO;


public class FacultyDto {

	private Long id;
	
	private String name;
	
	private String phoneNumber;
	
	private String address;
	
	private String department;

	public FacultyDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FacultyDto(Long id, String name, String phoneNumber, String address, String department) {
		super();
		this.id = id;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.address = address;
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

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "FacultyDto [id=" + id + ", name=" + name + ", phoneNumber=" + phoneNumber + ", address=" + address
				+ ", department=" + department + "]";
	}
	
	
	
	
}
