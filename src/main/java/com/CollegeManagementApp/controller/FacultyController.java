package com.CollegeManagementApp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.DTO.FacultyDto;
import com.CollegeManagementApp.Entities.Faculty;
import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.repo.IUserRepo;
import com.CollegeManagementApp.service.IFacultyService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/faculty")
@CrossOrigin(origins = "*")
public class FacultyController {

	@Autowired
	private IFacultyService facultyService;
	
	@Autowired
	private IUserRepo userRepo;
	
	
	@Operation(summary="Add a new Faculty")
	@PostMapping("/add/Faculty")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> addFaculty(@RequestBody Faculty faculty) {
		            User user = userRepo.findTopByOrderByIdDesc();
		            System.out.println("User info "+user);
		return ResponseEntity.ok(facultyService.saveFaculty(faculty, user.getId()));
	}
	
	@Operation(summary="Get a faculty by id")
	
	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<FacultyDto> getFacultyById(@PathVariable Long id){
		return ResponseEntity.ok(facultyService.getFacultyDetailsById(id));
	}
	
	@Operation(summary="Get all faculties")
	@GetMapping("/all/faculties")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Faculty>> getAllFaculties(){
		return ResponseEntity.ok(facultyService.getAllFacultyDetails());
	}
	
	@Operation(summary="Update a faculty")
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Map<String,Object>> updateFaculty(@PathVariable Long id,@RequestBody Faculty faculty)
	{
		return ResponseEntity.ok(facultyService.updateFaculty(id, faculty));
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary="Delete Faculty")
	public ResponseEntity<Void> deleteFaculty(@PathVariable Long id) {
		facultyService.deleteFaculty(id);
		return ResponseEntity.noContent().build();		
	}
	
}
