package com.CollegeManagementApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.CollegeManagementApp.Entities.Student;
import com.CollegeManagementApp.view.StudentMarksView;

public interface IStudentRepo extends JpaRepository<Student,Long> {

	@Query(value="SELECT s.name ,sb.subject,m.marks"+
			"FROM student s join marks m on s.id=m.student_id join subject sb on sb.id=m.subject_id",nativeQuery=true)
			public StudentMarksView showMarks(Long id);
	
	public List<Student> findByCourse_Id(Long id);

}
