package com.CollegeManagementApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.service.JwtTokenService;
import com.CollegeManagementApp.service.UserService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/auth")
//@CrossOrigin(origins = "*")
public class UserController 
{

	@Autowired
	private UserService userService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JwtTokenService jwtToken;
	
//	BCryptPasswordEncoder bCrypt=new BCryptPasswordEncoder();
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/register")
	@Operation(summary="Register a new User")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> regiserUser(@RequestBody User user) {
		String password=user.getPassword();
		String encodedPassword=passwordEncoder.encode(password);
		user.setPassword(encodedPassword);
		return ResponseEntity.ok(userService.register(user));
	}
	
	@PostMapping("/login")
	@Operation(summary="User is trying to login")
	public ResponseEntity<String> login(@RequestBody User user){
		System.out.println("This is login request..");
		try {
		Authentication authentication=authManager
				   .authenticate(new UsernamePasswordAuthenticationToken(user.getEmailAddres(),user.getPassword()));
		if(authentication.isAuthenticated()){
			
			return ResponseEntity.ok(jwtToken.generateToken(user.getEmailAddres()));
		}
		else
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("Invalid Credentials..try again");
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("Invalid Credentials..! try again");
		}
	}
	
	@Operation(summary="Deleting a User...s")
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {
	  return userService.deleteUser(id);
	}
	
}
