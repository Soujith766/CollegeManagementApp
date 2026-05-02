package com.CollegeManagementApp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.exception.UserNotFoundException;
import com.CollegeManagementApp.repo.IUserRepo;

@Service
public class UserService {

	private static final Logger logger=LoggerFactory.getLogger(UserService.class);
	@Autowired
	private IUserRepo userRepo;
	
	public String register(User user) {
		logger.info("Register a new user");
		
		if(userRepo.existsByEmailAddres(user.getEmailAddres()))
		{
			logger.warn("Email id is already exist");
			throw new RuntimeException("Email is in use..try different email");
		}
		
		userRepo.save(user);
	    System.out.println("This is User"+user);
		logger.info("User saved with primary details");
		return user.getRole();
	}
	
	public String forgorPassword(User user) {
		logger.info("Fetching password by email address"+user.getEmailAddres());
		return userRepo.findPasswordByUsername(user.getEmailAddres());
	}
	
	
	public String deleteUser(Long id) {
		logger.info("Deleting a user...");
		User user = userRepo.findById(id).orElseThrow(()->new UserNotFoundException("User not found with given id"));
		userRepo.delete(user);
		return "User deleted succesfully...";
	}
	
}
