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

import com.CollegeManagementApp.DTO.StudentDto;
import com.CollegeManagementApp.Entities.Student;
import com.CollegeManagementApp.repo.IParentRepo;
import com.CollegeManagementApp.repo.IUserRepo;
import com.CollegeManagementApp.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@CrossOrigin(origins="*")
@RequestMapping("/student")
public class StudentController {

	
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private IUserRepo userRepo;
	
	@Autowired
	private IParentRepo parentRepo;
	
	@PostMapping("/addStudent")
    @Operation(summary="Add a new student")
	public ResponseEntity<String> addStudent(@RequestBody Student student){
		Long user_id=userRepo.findTopByOrderByIdDesc().getId();
		Long parent_id=parentRepo.findTopByOrderByIdDesc().getId();
		              
		return ResponseEntity.ok(studentService.addStudent(student, user_id, parent_id));
	}
	
	@GetMapping("/{id}")
	@Operation(summary="Find a student")
	public ResponseEntity<StudentDto> getStudent(@PathVariable Long id){
		return ResponseEntity.ok(studentService.fetchStudnetById(id));
	}
	
	@GetMapping("/allStudents")
	@Operation(summary="Find all students")
	public ResponseEntity<List<Student>> findAllStudents(){
		return ResponseEntity.ok(studentService.fetchAllStudents());
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary="Delete a student")
	public ResponseEntity<String> deleteStudent(@PathVariable Long id){
		return ResponseEntity.ok(studentService.deleteStudentById(id));

	}
	@PutMapping("/{id}")
	@Operation(summary="Update a student")
	public ResponseEntity<Map<String,Object>> updateStudent(@PathVariable Long id,@RequestBody Student student){
		return ResponseEntity.ok(studentService.updateStudent(id, student));
	}
	
	@GetMapping("/students/{id}")
	public ResponseEntity<List<StudentDto>> fetchStudentsByCourseId(@PathVariable Long id){
		return ResponseEntity.ok(studentService.fetchAllStudentsByCourseId(id));
	}
	
}
