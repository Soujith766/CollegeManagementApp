package com.CollegeManagementApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.Entities.Attendence;
import com.CollegeManagementApp.service.AttendenceService;

@RestController
@RequestMapping("/attendence")
@CrossOrigin(origins="*")
public class AttendenceController {
    
   @Autowired
   private AttendenceService service;
   
   @PostMapping("/addAttendence")
   public ResponseEntity<String> addAttendence(@RequestBody Attendence attendence){
	 String message = service.addAttendence(attendence);
	 return new ResponseEntity<>(message,HttpStatus.OK);
   }
	
}
