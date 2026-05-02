package com.CollegeManagementApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.Attendence;
import com.CollegeManagementApp.exception.AttendenceNotFoundException;
import com.CollegeManagementApp.repo.IAttendenceRepo;
import com.CollegeManagementApp.repo.IStudentRepo;

@Service
public class AttendenceService {

	
   @Autowired
   private IAttendenceRepo attendenceRepo;
   
   public String addAttendence(Attendence attendence) {
	   if(attendence!=null) {
	   attendenceRepo.save(attendence);
	   return "Attendence added successfully..";
	   }
	   return "Attendence not saved..";
   }
   
//   public String updateAttendence(Long id,Attendence attendence) {
//	    Attendence existAtten = attendenceRepo.findById(id)
//	    		.orElseThrow(()->new AttendenceNotFoundException("Attendence not found exception"));
//	    existAtten.setStatus(attendence.getStatus());
//	    return "Attendence sucessfully updated";
//   }
//	
}
