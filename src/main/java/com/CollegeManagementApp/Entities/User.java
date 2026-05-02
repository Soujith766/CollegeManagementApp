package com.CollegeManagementApp.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;

@Entity
@Table(name="User")
public class User {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Email(message="Invalid email..!")
	@Column(unique=true)
	private String emailAddres;
	
	private String password;
	
	private String role;
	
	private boolean enabled;

	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(Long id, String emailAddres, String password, String role, boolean enabled) {
		super();
		this.id = id;
		this.emailAddres = emailAddres;
		this.password = password;
		this.role = role;
		this.enabled = enabled;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmailAddres() {
		return emailAddres;
	}

	public void setEmailAddres(String emailAddres) {
		this.emailAddres = emailAddres;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isEnabled() {
		return enabled;
	}

	

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", emailAddres=" + emailAddres + ", password=" + password + ", role=" + role
				+ ", enabled=" + enabled + "]";
	}
	
	
	
}
