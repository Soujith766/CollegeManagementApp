package com.CollegeManagementApp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.Entities.Parent;
import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.exception.UserNotFoundException;
import com.CollegeManagementApp.repo.IUserRepo;
import com.CollegeManagementApp.service.ParentService;
import com.CollegeManagementApp.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/parent")
public class ParentController {
	
	@Autowired
	private ParentService parentService;
	
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private IUserRepo userRepo;

	@PostMapping
	@PreAuthorize("hashRole('ADMIN')")
	@Operation(summary="Add a parent")
	public ResponseEntity<Map<String,Object>> addParent(@RequestBody Parent parent) {
		 Long userId = userRepo.findTopByOrderByIdDesc().getId();
		 
			 
		return ResponseEntity.ok(parentService.saveParentDetails(parent,userId));
	}
	
	@GetMapping("/{id}")
	@PreAuthorize("hashRole('ADMIN')")
	@Operation(summary="Get a parent")
	public ResponseEntity<Parent> findParent(Long id){
		return ResponseEntity.ok(parentService.fetchParentById(id));
	}
	
	@GetMapping("/all/parents")
	@PreAuthorize("hashRole('ADMIN')")
	@Operation(summary="Find all parents")
	public ResponseEntity<List<Parent>> getAllParents(){
		return ResponseEntity.ok(parentService.fetchAllParentDetails());
	}
	
	@PutMapping("/{id}")
	@PreAuthorize("hashRole('ADMIN')")
	@Operation(summary="Updating a parent")
	public ResponseEntity<Map<String,Object>> updateParent(@PathVariable Long id,@RequestBody Parent parent){
		
		return ResponseEntity.ok(parentService.updateParent(id, parent));
	}
}
