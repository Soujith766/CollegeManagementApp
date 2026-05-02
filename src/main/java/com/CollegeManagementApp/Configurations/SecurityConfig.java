package com.CollegeManagementApp.Configurations;

import java.util.Arrays;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private static final Logger logger=Logger.getLogger(SecurityConfig.class.getName());
	
	@Autowired
	private JwtFilter filter;

	@Autowired
	private UserDetailsService userDetailsService;

	@Bean
	public AuthenticationManager authAManager(AuthenticationConfiguration authConfig) throws Exception{
	
		return authConfig.getAuthenticationManager();	
	}
	
	@Bean
	public AuthenticationProvider authProvider() {
		System.out.println("This authentiction provider..");
		DaoAuthenticationProvider daoAuth=new DaoAuthenticationProvider();
		daoAuth.setUserDetailsService(userDetailsService);
		daoAuth.setPasswordEncoder(passWordEncoder());
		return daoAuth;
	}
	
	@Bean
	public PasswordEncoder passWordEncoder() {
		// TODO Auto-generated method stub
		return new BCryptPasswordEncoder();
	}


	@Bean
	public SecurityFilterChain sucurityFilter(HttpSecurity http)throws Exception {
		
		logger.info("Configuring security filters");
		
			 return	http.cors(cors->{
					cors.configurationSource(corsConfigurationSource());
				})
				.csrf(csrf->csrf.disable())
				.authorizeHttpRequests(request->request
				.requestMatchers("/auth/login").permitAll()
				.requestMatchers(HttpMethod.GET,"/faculty/{id}","/student/allStudents")
				.hasAnyRole("ADMIN","FACULTY")
				.requestMatchers("/faculty/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/parent/{id}").hasAnyRole("ADMIN","PARENT")
				.requestMatchers("/parent/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/student/{id}","/marks/{id}").hasAnyRole("ADMIN","PARENT","FACULTY","STUDENT")
				.requestMatchers("/student/students/{id}").hasRole("FACULTY")
				.requestMatchers("/student/**").hasRole("ADMIN")
				.requestMatchers("/subject/subjects/{id}").hasRole("FACULTY")
				.requestMatchers("/subject/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.GET, "/course/courseDtos").hasRole("FACULTY")
				.requestMatchers("/course/**").hasRole("ADMIN")
				.requestMatchers("/admin/**","/auth/register").hasRole("ADMIN")
				.requestMatchers("/marks/**").hasRole("FACULTY")
				.requestMatchers(HttpMethod.GET,"/notice").hasRole("STUDENT")
				.requestMatchers("/notice/**").hasRole("FACULTY")
				.anyRequest().authenticated())
				.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.logout(logout->logout
						.logoutUrl("/auth/logout")
						.logoutSuccessHandler((request, response, authentication)->{
							String token = request.getHeader("Authorization");
							if(token!=null && token.startsWith("Bearer ")){
								token=token.substring(7);
								JwtFilter.addToken(token);
								logger.info("Token added to block list successfully");	
							}
							response.setStatus(HttpServletResponse.SC_OK);
							response.getWriter().write("Sucessfully logged out");
							response.getWriter().flush();
						}
						))
				.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
				.build();				       	
	}
     @Bean
	public  CorsConfigurationSource corsConfigurationSource() {
    	 logger.info("Configuring CORS Configuration.");
         CorsConfiguration configuration = new CorsConfiguration();
         configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000")); // Replace with your frontend URL
         configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
         configuration.setAllowedHeaders(Arrays.asList("authorization", "content-type", "x-auth-token"));
         configuration.setExposedHeaders(Arrays.asList("x-auth-token"));
         configuration.setAllowCredentials(true);

         UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
         source.registerCorsConfiguration("/**", configuration);

         logger.info("CORS Configuration successfully set.");
         return source;
	}
	
}
