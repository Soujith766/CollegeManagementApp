package com.CollegeManagementApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Department;

public interface IDeptRepo extends JpaRepository<Department, Long> {

}
