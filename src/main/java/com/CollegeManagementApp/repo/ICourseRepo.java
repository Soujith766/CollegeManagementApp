package com.CollegeManagementApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Course;

public interface ICourseRepo extends JpaRepository<Course, Long> {
	
	

}
