package com.CollegeManagementApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Attendence;

public interface IAttendenceRepo extends JpaRepository<Attendence, Long> {

	
	
}
