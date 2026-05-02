package com.CollegeManagementApp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.Parent;
import com.CollegeManagementApp.Entities.Student;
import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.exception.ParentNotFoundException;
import com.CollegeManagementApp.exception.UserNotFoundException;
import com.CollegeManagementApp.repo.IParentRepo;
import com.CollegeManagementApp.repo.IStudentRepo;
import com.CollegeManagementApp.repo.IUserRepo;

@Service
public class ParentService {

	private static final Logger logger=Logger.getLogger(ParentService.class.getName());
	
	@Autowired
	private IParentRepo parentRepo;
	
	@Autowired
	private IStudentRepo studentRepo;
	
	@Autowired
	private IUserRepo userRepo; 
	
	public Map<String,Object> saveParentDetails(Parent parent, Long userId){
		logger.info("Saving a Parent details..");
		
		User user = userRepo.findById(userId)
		.orElseThrow(()->new UserNotFoundException("User not found with given details..!"));;
		parent.setUser(user);
		parentRepo.save(parent);
		Map<String,Object> map=new HashMap<>();
		map.put("msg","Successfully saved with below details..");
		map.put("parentInfo",parent);
		logger.info("Saved Successfully");

		return map;	
	}
	
	public Parent fetchParentById(Long id) {
		logger.info("fetching Parent by id"+id);
	   Student student = studentRepo.findById(id).orElseThrow(()->new ParentNotFoundException("Parent not found with given  id"+id));
	    return student.getGuardian();
	}
	
	public List<Parent> fetchAllParentDetails(){
		logger.info("Getting all Parent information");
		return parentRepo.findAll();
	}
	
	public String deleteParentById(Long id) {
		logger.info("Deleting Parent by id"+id);
		Parent parent = parentRepo.findById(id).orElseThrow(()->new ParentNotFoundException("Parent not found with given id"+id));
	    parentRepo.delete(parent);
	    logger.info("Successfully deleted");
	    return "Sucessfully deleted with given id"+id;
	}
	public Map<String,Object> updateParent(Long id,Parent updatedParent){
		
		Parent parent = parentRepo.findById(id).orElseThrow(()->new ParentNotFoundException("Parent not found with given id"+id));
	    parent.setParent(updatedParent.getParent());
	    parent.setAddress(updatedParent.getAddress());
//	    parent.setEmailAddress(updatedParent.getEmailAddress());
	    parent.setPhoneNumber(updatedParent.getPhoneNumber());
	    
	   Map<String,Object> result=new HashMap<>();
	   result.put("msg","Successfully updated with given id"+id);
	   result.put("updatedParent",parent);
	   return result;    
	}

	
}
