package com.CollegeManagementApp.service;

import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.Marks;
import com.CollegeManagementApp.exception.StudentNotFoundException;
import com.CollegeManagementApp.repo.IStudentRepo;
import com.CollegeManagementApp.repo.MarksRepo;
import com.CollegeManagementApp.view.StudentMarksView;

@Service
public class MarksService {

	private static final Logger logger=Logger.getLogger(MarksService.class.getName());
	
	@Autowired
	private MarksRepo marksRepo;
	
	@Autowired
	private IStudentRepo studenRepo;
	
	public String addMarks(Marks marks) {
		
		studenRepo.findById(marks.getStudent().getId())
		.orElseThrow(()->new StudentNotFoundException("Student not found with given id"+marks.getStudent().getId()));
		logger.info("Adding Marks..");
		marksRepo.save(marks);
	   logger.info("Marks added successfully");
	   return "Marks added successfully for student id"+marks.getStudent().getId();      
	}
	
	public String updateMarks(Marks marks) {
		
		studenRepo.findById(marks.getStudent().getId())
		.orElseThrow(()->new StudentNotFoundException("Student not found with given id"+marks.getStudent().getId()));
		logger.info("Updating Marks...");
		marksRepo.save(marks);
		return "Successfully updated...";
		}

	public StudentMarksView showMarks(Long id) {
		studenRepo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with given id"+id));
	    return studenRepo.showMarks(id);
	}
}
