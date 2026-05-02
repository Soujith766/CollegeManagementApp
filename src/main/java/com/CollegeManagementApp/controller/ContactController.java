package com.CollegeManagementApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.Entities.Contact;
import com.CollegeManagementApp.service.ContactService;

@RestController
@RequestMapping("/contact")
@CrossOrigin(origins="*")
public class ContactController {

	
	@Autowired
	private ContactService service;	
}
