package com.CollegeManagementApp.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Faculty;

public interface IFacultyRepo extends JpaRepository<Faculty,Long> {

	
}
