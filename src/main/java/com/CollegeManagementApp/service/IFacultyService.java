package com.CollegeManagementApp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.DTO.FacultyDto;
import com.CollegeManagementApp.Entities.Faculty;
import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.exception.FacultyNotFoundException;
import com.CollegeManagementApp.exception.UserNotFoundException;
import com.CollegeManagementApp.repo.IFacultyRepo;
import com.CollegeManagementApp.repo.IUserRepo;

@Service
public class IFacultyService {

	private static final Logger logger=Logger.getLogger(IFacultyService.class.getName());
	
	@Autowired
	private IFacultyRepo facultyRepo;
	
	@Autowired
	private DepartmentService deptService;
	
	@Autowired
	private IUserRepo userRepo;
	
	public String saveFaculty(Faculty faculty, Long id){
		logger.info("Attempting to save a new faculty..!");
		User user = userRepo.findById(id).orElseThrow(()->new UserNotFoundException("User Not Found with given id"+ id));
		faculty.setUser(user);
		Faculty facultyRes = facultyRepo.save(faculty);
		String message=" Faculty successfully Saved...with id "+facultyRes.getId();
		return message;
	}
	
	public FacultyDto getFacultyDetailsById(Long id){
		logger.info("Fetching faculty details by"+id);
		 Faculty faculty = facultyRepo.findById(id)
				  .orElseThrow(()->new FacultyNotFoundException("Faculty not found with given id"+id));	
		 FacultyDto dto=new FacultyDto(
				 faculty.getId(),
				 faculty.getName(),
				 faculty.getPhoneNumber(),
				 faculty.getAddress(),
				 faculty.getDepartment().getName()
				 
				 );
		 return dto;
	}
	
	
	public List<Faculty> getAllFacultyDetails(){
		logger.info("Fetching All Tour with Details");
		return facultyRepo.findAll();
	}
	
	public void deleteFaculty(Long id) {
		logger.info("Deleting a faculty by id");
		Faculty faculty = facultyRepo.findById(id)
				.orElseThrow(()->new FacultyNotFoundException("Faculty not Found With given ID"));	
		facultyRepo.delete(faculty);
		logger.info("Faculty Deleted Successfully with"+id);
	}
	public Map<String,Object> updateFaculty(Long id,Faculty updatedFaculty) {
	logger.info("Updating Faculty by id"+id);
	Faculty existingFaculty = facultyRepo.findById(id).orElseThrow(()->new FacultyNotFoundException("Faculty not found with given id"));
	
	if(updatedFaculty.getDepartment()!=null)
	{
		deptService.updateDeptByid(existingFaculty.getDepartment().getId(),updatedFaculty.getDepartment());
	}
	existingFaculty.setName(updatedFaculty.getName());
	existingFaculty.setPhoneNumber(updatedFaculty.getPhoneNumber());
	existingFaculty.setAddress(updatedFaculty.getAddress());
	Faculty savedFaculty = facultyRepo.save(existingFaculty);
	
	Map<String,Object> response=new HashMap<>();
	response.put("msg","Successfully Updated..with given info");
	response.put("Updated Faculty",savedFaculty);
	return response;
	}
	
}
	