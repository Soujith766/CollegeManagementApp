package com.CollegeManagementApp.Configurations;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.CollegeManagementApp.service.JwtTokenService;
import com.CollegeManagementApp.service.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	private static final Logger logger=LoggerFactory.getLogger(JwtFilter.class.getName());
	
	
	private static final Set<String> blockedTokens=Collections.synchronizedSet(new HashSet<>());
	
	public static void addToken(String token) {
		blockedTokens.add(token);
		logger.info("Token added into blocked list");
	}
	
	private boolean isTokenBlocked(String token) {

		return blockedTokens.contains(token);
	}
	@Autowired
	private JwtTokenService tokenService;
	
	@Autowired
	private MyUserDetailsService userService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		           
		         System.out.println("This is do filter internal..");
		  
		       String token=request.getHeader("Authorization");
		       logger.info("Getting bearer token "+token);
		       String name=null;
		       
		       if(token !=null ) {
		    	   if(token.startsWith("Bearer ")) {
		    		   token=token.substring(7);
		    	   }
		    	   if(isTokenBlocked(token)) {
		    		   logger.warn("Block listed token detected");
		    		   response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    		   response.getWriter().write("Token has been invalidated...please login again");
		    		   return;//stop further processing 
		    	   }
		    	   try {
		    		   name=tokenService.extractUserName(token);
		    		   logger.info("Extracted user name:"+name);
		    	   }catch(Exception e) {
		    		   logger.error("Error while extracting user name");
		    	   }
		    	  
		    	   if(name != null && SecurityContextHolder.getContext().getAuthentication() == null) {
		    		   
		    		   UserDetails userDetails = userService.loadUserByUsername(name);
		    		   if(tokenService.tokenValidation(token, userDetails)) {
		    			   UsernamePasswordAuthenticationToken authToken =
		                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
		                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));  // Attach request details
		                    SecurityContextHolder.getContext().setAuthentication(authToken);
		                    logger.info("Token successfully authenticated");
		    		   }else {
		    			   logger.warn("Token invalidated");
		    		   }
		    		   
		    	   }
		    	   
		       }
		       
	filterChain.doFilter(request, response);
}
}
