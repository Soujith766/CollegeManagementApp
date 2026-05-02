package com.CollegeManagementApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Parent;
import com.CollegeManagementApp.Entities.Student;

public interface IParentRepo extends JpaRepository<Parent, Long> {

//	@EntityGraph(attributePaths = "parent")
//	Optional<Parent> findById(Long id);
//	
	Parent findTopByOrderByIdDesc();

}
