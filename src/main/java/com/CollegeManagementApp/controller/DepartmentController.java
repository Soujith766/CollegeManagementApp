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

import com.CollegeManagementApp.Entities.Department;
import com.CollegeManagementApp.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class DepartmentController {

	@Autowired
	private DepartmentService deptService;
	
	@Operation(summary="Add a new Department")
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public  ResponseEntity<String> addNewDepartment(@RequestBody Department dept){
		return ResponseEntity.ok(deptService.addDept(dept));
	}
	
	@Operation(summary="Get a department by id")
	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Department> findDepartmentById(@PathVariable Long id){
	
		return  ResponseEntity.ok(deptService.findDeptById(id));
			
	}
	@Operation(summary="Get all departments")
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Department>> findAllDepartments(){
		return ResponseEntity.ok(deptService.findAllDepatments());
	}
	
	@Operation(summary="Update a department by id")
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Map<String,Object>> updateDepartment(@PathVariable Long id,@RequestBody Department dept){
		return ResponseEntity.ok(deptService.updateDeptByid(id, dept));
	}
	
	@Operation(summary="Delete a department by id")
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteDepartment(@PathVariable Long id){
		deptService.deleteDept(id);
		return ResponseEntity.noContent().build();
	}
}
