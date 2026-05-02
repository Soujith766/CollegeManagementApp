package com.CollegeManagementApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.CollegeManagementApp.Entities.Contact;
import com.CollegeManagementApp.exception.ContactNotFoundException;
import com.CollegeManagementApp.repo.IContactRepo;

@Service
public class ContactService {

	@Autowired
	IContactRepo contactRepo;
	
	public String addContact(@RequestBody Contact contact) {
		
		contactRepo.save(contact);
		return "Contact added successfully..";	
	}
	
	public Contact findContactById(Long id) {
		return contactRepo.findById(id).orElseThrow(()->new ContactNotFoundException("Contact not found with given id"));
	}
	
	public String upDateContact(Long id,Contact contact) {
		 Contact existContact = contactRepo.findById(id).orElseThrow(()->new ContactNotFoundException("Contact not found with given id"));
		 existContact.setPhoneNumber(contact.getPhoneNumber());
		 existContact.setEmailAddress(contact.getEmailAddress());
		 return "Contact Updated Successfully";
	}
	
	
	
}
