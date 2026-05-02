package com.CollegeManagementApp.DTO;

import com.CollegeManagementApp.Entities.Course;
import com.CollegeManagementApp.Entities.Parent;

public class StudentDto {
	
	private Long id;
	
	private String name;
	
	private String standard;
	
	private Long guadianId;
	
	private Long courseId;

	public StudentDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public StudentDto(Long id, String name, String standard, Long guadianId, Long courseId) {
		super();
		this.id = id;
		this.name = name;
		this.standard = standard;
		this.guadianId = guadianId;
		this.courseId = courseId;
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

	public Long getGuadianId() {
		return guadianId;
	}

	public void setGuadianId(Long guadianId) {
		this.guadianId = guadianId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	
	

}
