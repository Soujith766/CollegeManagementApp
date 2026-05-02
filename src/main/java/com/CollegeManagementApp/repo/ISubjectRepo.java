package com.CollegeManagementApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.CollegeManagementApp.Entities.Subject;

public interface ISubjectRepo extends JpaRepository<Subject,Long> {
	
	
	@Modifying
	@Query(value = "UPDATE subject SET faculty_id = :facultyId WHERE id = :subjectId", nativeQuery = true)
	int updateFacultyBySubjectId(@Param("facultyId") Long facultyId, @Param("subjectId") Long subjectId);
	
	List<Subject> findByCourse_Id(Long id);
}
