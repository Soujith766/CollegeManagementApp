package com.CollegeManagementApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Marks;

public interface MarksRepo extends JpaRepository<Marks,Long> {

	
}
