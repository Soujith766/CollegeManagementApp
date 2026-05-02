package com.CollegeManagementApp.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Course {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "It's required..")
	private String course_name;
	
	@NotBlank(message = "It's required..")
	private float duration;
	
	@NotBlank(message = "It's required..")
	private String course_code;
	
	@ManyToOne
	@JoinColumn(name = "dept_id")
	private Department department;

	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Course(Long id, @NotBlank(message = "It's required..") String course_name,
			@NotBlank(message = "It's required..") float duration,
			@NotBlank(message = "It's required..") String course_code, Department department) {
		super();
		this.id = id;
		this.course_name = course_name;
		this.duration = duration;
		this.course_code = course_code;
		this.department = department;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCourse_name() {
		return course_name;
	}

	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}

	public float getDuration() {
		return duration;
	}

	public void setDuration(float duration) {
		this.duration = duration;
	}

	public String getCourse_code() {
		return course_code;
	}

	public void setCourse_code(String course_code) {
		this.course_code = course_code;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Course [id=" + id + ", course_name=" + course_name + ", duration=" + duration + ", course_code="
				+ course_code + ", department=" + department + "]";
	}
	
	
	
}
