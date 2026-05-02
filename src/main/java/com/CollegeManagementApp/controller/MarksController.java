package com.CollegeManagementApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.Entities.Marks;
import com.CollegeManagementApp.service.MarksService;
import com.CollegeManagementApp.service.StudentService;
import com.CollegeManagementApp.view.StudentMarksView;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/marks")
@CrossOrigin(origins = "*")
public class MarksController {

	@Autowired
	private MarksService marksService;
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/addMarks")
	@PreAuthorize("hasRole('ADMIN'")
	@Operation(summary="Add marks")
	public ResponseEntity<String> addMarks(@RequestBody Marks marks) {
		if(marks==null) {
		System.out.println("Marks "+marks);
		}
		return ResponseEntity.ok(marksService.addMarks(marks));
	}
	
	@PostMapping("/updateMarks")
	@Operation(summary="Update marks")
	public ResponseEntity<String> updateMarks(Marks marks)
	{
		return ResponseEntity.ok(marksService.addMarks(marks));
	}
	
	@GetMapping("/{id}")
	@Operation(summary="Show marks")
	public ResponseEntity<StudentMarksView>showMarks(Long id) {
	
		return ResponseEntity.ok(marksService.showMarks(id));
	}
	
}
