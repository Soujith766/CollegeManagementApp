package com.CollegeManagementApp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.repo.IUserRepo;

@Service
@Primary
public class MyUserDetailsService implements UserDetailsService{

	@Autowired
	private IUserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		System.out.println("This is user"+username);
		Optional<User> user = userRepo.findByEmailAddres(username);
		if(user.isEmpty())
		{
			throw new UsernameNotFoundException("User not found for email id"+username);
		}
		
		return new UserPrinciple(user);
	}
	
	

}
