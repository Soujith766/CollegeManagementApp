package com.CollegeManagementApp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.Department;
import com.CollegeManagementApp.exception.DepartmentNotFoundException;
import com.CollegeManagementApp.repo.IDeptRepo;

@Service
public class DepartmentService {
	
	private static final Logger logger=Logger.getLogger(DepartmentService.class.getName());
	
	@Autowired
	private IDeptRepo deptRepo;
	
	public String addDept(Department dept) {
		
		logger.info("Adding a new Department");
		deptRepo.save(dept);
		return "Department Added Successfully..!";	
	}

	public void deleteDept(Long id) {
		logger.info("Deleting department with id"+id);
		Department dept = deptRepo.findById(id)
		.orElseThrow(()->new DepartmentNotFoundException("Department not found with given id"+id));
	   deptRepo.delete(dept);
	   logger.info("Department deleted with given id"+id);         
	}
	
	public Department findDeptById(Long id) {
		 return deptRepo.findById(id).orElseThrow(()->new DepartmentNotFoundException("Department not found exception with given id"+id));		
	}
	
	public List<Department> findAllDepatments(){
		logger.info("Fetching all department details");;
		return deptRepo.findAll();
	}
	
	public Map<String,Object> updateDeptByid(Long id,Department updatedDept) {
		logger.info("Updating department with given id"+id);
		Department existingDept = deptRepo.findById(id).orElseThrow(()->new DepartmentNotFoundException("Department not found with given id"));
		existingDept.setName(updatedDept.getName());
		existingDept.setCode(updatedDept.getCode());
		existingDept.setHead(updatedDept.getHead());
		existingDept.setPhoneNumber(updatedDept.getPhoneNumber());
		
		 Department updated = deptRepo.save(existingDept);
		 
		 Map<String,Object> response=new HashMap<>();
		 response.put("msg","Successfully updated with below information...");
		 response.put("Updated Department",updated);
		 return response;
	}
	
}
