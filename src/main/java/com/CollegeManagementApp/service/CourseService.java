package com.CollegeManagementApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.DTO.CourseDto;
import com.CollegeManagementApp.Entities.Course;
import com.CollegeManagementApp.exception.CourseNotFoundException;
import com.CollegeManagementApp.repo.ICourseRepo;

@Service
public class CourseService {

	private static final Logger logger=Logger.getLogger(CourseService.class.getName());
	
	@Autowired
	private ICourseRepo courseRepo;	
	
	public String addCourse(Course course) {
		logger.info("Add a new Course");
		
			courseRepo.save(course);
			return "Successfull saved..";
	}
	
	public Course findCourseById(Long id) {
		logger.info("Finding course by id");
	Course course = courseRepo.findById(id).orElseThrow(()->new CourseNotFoundException("Course not found with given id "+id));
	return course;
	}
	
	public String deleteCourseById(Long id) {
		logger.info("Deleting course by id");
		Course course=courseRepo.findById(id).orElseThrow(()->new CourseNotFoundException("Course not found with given id "+id));
		courseRepo.delete(course);
		return "Course Sucessfully deleted with given id"+id;
	
	}
	
	public List<Course> findAllCourses(){
		logger.info("Getting all courses..!");
		return courseRepo.findAll();
	}
	
	public Course updateCourse(Course course, Long id) {
		
		logger.info("Updating course");
		Course result=courseRepo.findById(id).orElseThrow(()->new CourseNotFoundException("Course not found with given id " +id));
		result.setCourse_name(course.getCourse_name());
		result.setCourse_code(course.getCourse_code());
		result.setDepartment(course.getDepartment());
		result.setDuration(course.getDuration());
		return courseRepo.save(result);
	}
	
	public List<CourseDto> findCourseDto() {
		List<Course> courses = courseRepo.findAll();
		List<CourseDto> listDto=new ArrayList<>();
		
		for(int i=0;i<courses.size();i++) {
			
			CourseDto dto=new CourseDto();
			dto.setId(courses.get(i).getId());
			dto.setCourse_name(courses.get(i).getCourse_name());
			listDto.add(dto);
		}
		
		return listDto;
	}
}
