package com.CollegeManagementApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.DTO.CourseDto;
import com.CollegeManagementApp.Entities.Course;
import com.CollegeManagementApp.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/course")
@CrossOrigin(origins="*")

public class CourseController {

@Autowired
private CourseService service;

@PostMapping
@Operation(summary="Adding a new Course")
public ResponseEntity<String> addCourse(@RequestBody Course course) {
	
	return ResponseEntity.ok(service.addCourse(course));
}
	
@GetMapping("/{id}")
@Operation(summary="Finding a course by id")
public ResponseEntity<Course> findCourseById(@PathVariable Long id){
	
	return ResponseEntity.ok(service.findCourseById(id));
}

@GetMapping
@Operation(summary="Getting all courses..")
public ResponseEntity<List<Course>> findAllCourses(){
	
	return ResponseEntity.ok(service.findAllCourses());
}

@PutMapping
@Operation(summary="Update  a course")
public ResponseEntity<Course> updateCourse(@RequestBody Course course, @PathVariable Long id){
	
	return ResponseEntity.ok(service.updateCourse(course, id));
	
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteCourse(@PathVariable Long id){
	
	return ResponseEntity.ok(service.deleteCourseById(id));
}

@GetMapping("/courseDtos")
public  ResponseEntity<List<CourseDto>> fetchAllCourseDto(){
	
	return ResponseEntity.ok(service.findCourseDto());
}

}


