package com.CollegeManagementApp.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="Student")
public class Student {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="Name")
	@NotBlank(message="This is required.!!")
	@Size(min=2,max=20)
	private String name;
	
	@NotBlank(message="This is required!!")
	@Column(name="Standard")
	private String standard;

//	@NotBlank(message="This is required..!")
//	@Column(name="Email Address",nullable=false)
//	@Email(message="Invalid Email..")
//	private String email;
//	
//	@NotBlank(message="This is required..!")
//	@Size(min=4,max=10,message="Password should be atleast 4 characters..")
//	@Column(name="Password",nullable=false)
//	private String password;
	
    @ManyToOne
    @JoinColumn(name="parent_Id")
    //@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    //@JsonIgnore
	private Parent guardian;
    
    @OneToMany(mappedBy="student")
    @JsonIgnore
    private List<Marks> marks;
    
    @OneToOne
    @JoinColumn(name="user_id")
    private User user;
    
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "dept_id")
//    private Department department;

    @OneToOne
    @JoinColumn(name = "course_id")
    private Course course;

	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Student(Long id, @NotBlank(message = "This is required.!!") @Size(min = 2, max = 20) String name,
			@NotBlank(message = "This is required!!") String standard, Parent guardian, List<Marks> marks, User user,
			Course course) {
		super();
		this.id = id;
		this.name = name;
		this.standard = standard;
		this.guardian = guardian;
		this.marks = marks;
		this.user = user;
		this.course = course;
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


	public String getStandard() {
		return standard;
	}


	public void setStandard(String standard) {
		this.standard = standard;
	}


	public Parent getGuardian() {
		return guardian;
	}


	public void setGuardian(Parent guardian) {
		this.guardian = guardian;
	}


	public List<Marks> getMarks() {
		return marks;
	}


	public void setMarks(List<Marks> marks) {
		this.marks = marks;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public Course getCourse() {
		return course;
	}


	public void setCourse(Course course) {
		this.course = course;
	}

	

	

	
	
}
