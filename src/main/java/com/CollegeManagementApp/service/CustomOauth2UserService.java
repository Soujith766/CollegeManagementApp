package com.CollegeManagementApp.service;

import java.util.Optional;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.repo.IUserRepo;

@Service
public class CustomOauth2UserService extends DefaultOAuth2UserService{
 
	private static final Logger logger=Logger.getLogger(CustomOauth2UserService.class.getName());
	
	
	@Autowired
	private IUserRepo userRepo;
	
	@Override
	public OAuth2User loadUser(OAuth2UserRequest request) throws OAuth2AuthenticationException
	{
		logger.info("Loading OAuth2 user");
		OAuth2User authUser = super.loadUser(request);
		
		//extracting user details from oauth2 provider
		String email=authUser.getAttribute("email");
		
		
        logger.info("User details retrieved from OAuth2 provider: Email=" + email );

		Optional<User> existingUser = userRepo.findByEmailAddres(email);
		
//		if(existingUser.isEmpty()) {
//			logger.info("No existing user,Creating a new User with"+email);
//			
//			User newUser=new User();
//			newUser.setEmailAddres(email);
//			return null;
//		}
		return null;
		
		
	}
	
}
