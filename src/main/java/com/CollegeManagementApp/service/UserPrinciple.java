package com.CollegeManagementApp.service;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.CollegeManagementApp.Entities.User;

public class UserPrinciple implements UserDetails{

	private User user;
	
	public UserPrinciple(Optional<User> user) {
		this.user=user.get();
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	return Collections.singleton(new SimpleGrantedAuthority(user.getRole()));

	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getEmailAddres();
	}

	
}
