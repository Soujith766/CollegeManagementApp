package com.CollegeManagementApp.Entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity(name="Parent")
@Table(name="Parent")
public class Parent {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="Parent")
	private String parent;
	
	@Column(name="Phone_Number",unique=true,nullable=false)
	private String phoneNumber;
	
	
	@Column(name="Address",nullable=false)
	private String address;

//	@OneToMany(mappedBy="guardian",cascade=CascadeType.ALL,orphanRemoval=true)
//	private List<Student> students;
//	
	@OneToOne
	@JoinColumn(name="user_id")
	private User user;
	
	public Parent() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Parent(Long id, String parent, String phoneNumber, String address,  User user) {
		super();
		this.id = id;
		this.parent = parent;
		this.phoneNumber = phoneNumber;
		this.address = address;
		//this.students = students;
		this.user = user;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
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

//	public List<Student> getStudents() {
//		return students;
//	}
//
//	public void setStudents(List<Student> students) {
//		this.students = students;
//	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Parent [id=" + id + ", parent=" + parent + ", phoneNumber=" + phoneNumber + ", address=" + address
				+ ", students=" + ""+ ", user=" + user + "]";
	}

	


	
	         
}
