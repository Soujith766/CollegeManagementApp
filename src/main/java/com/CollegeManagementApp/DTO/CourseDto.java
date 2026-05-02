package com.CollegeManagementApp.DTO;

public class CourseDto {

	private Long id;
    
	private String course_name;
	
	private float duration;
	
	private String course_code;

	public CourseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CourseDto(Long id, String course_name, float duration, String course_code) {
		super();
		this.id = id;
		this.course_name = course_name;
		this.duration = duration;
		this.course_code = course_code;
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
	
	
}
