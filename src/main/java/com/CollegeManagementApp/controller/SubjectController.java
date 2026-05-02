package com.CollegeManagementApp.controller;

import java.util.List;
import java.util.Map;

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

import com.CollegeManagementApp.DTO.SubjectDto;
import com.CollegeManagementApp.Entities.Subject;
import com.CollegeManagementApp.service.SubjectService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("subject")
@CrossOrigin(origins = "*")
public class SubjectController {

	@Autowired
	private SubjectService subjectService;
	
	
	@PostMapping("/addSubject")
	@Operation(summary="Add a new subject")
	public ResponseEntity<String> addSubject(@RequestBody Subject subject){
		return ResponseEntity.ok(subjectService.addSubject(subject));
	}
	
	@GetMapping("/{id}")
	@Operation(summary="Find a subject")
	public ResponseEntity<Subject> findSubject(@PathVariable Long id){
		return ResponseEntity.ok(subjectService.findSubjectById(id));
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary="Delete a Subject")
	public ResponseEntity<String> deleteSubject(@PathVariable Long id){
		return ResponseEntity.ok(subjectService.deleteSubjectById(id));
	}
	
	@GetMapping("/allSubjects")
	@Operation(summary="Find all subjects")
	public ResponseEntity<List<Subject>> findAllSubject(){
		
		return ResponseEntity.ok(subjectService.fetchAllSubjects());
	}
	
	@PutMapping("/updateSubject")
	@Operation(summary="Update a subject")
	public ResponseEntity<Map<String,Object>> updateSubject(@PathVariable Long id,@RequestBody Subject subject){
		return ResponseEntity.ok(subjectService.updateSubject(id, subject));
	}
	
	@PutMapping("/{facultyId}/{subjectId}")
	public ResponseEntity<String> updateFacultyForSubject(@PathVariable Long facultyId,@PathVariable Long subjectId){
		
		return ResponseEntity.ok(subjectService.updateFacultyForSubject(facultyId, subjectId));
	}
	
	@GetMapping("/subjects/{id}")
	public ResponseEntity<List<SubjectDto>> getSubjectsByCourseId(@PathVariable Long id){
		
		return ResponseEntity.ok(subjectService.getAllSubjectByCourse(id));
	}
}

