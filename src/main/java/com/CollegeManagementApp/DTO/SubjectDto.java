package com.CollegeManagementApp.DTO;

public class SubjectDto {

	private Long id;
	
	private String subject;

	public SubjectDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SubjectDto(Long id, String subject) {
		super();
		this.id = id;
		this.subject = subject;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	
	
}
