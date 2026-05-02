package com.CollegeManagementApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.CollegeManagementApp.Entities.User;

public interface IUserRepo extends JpaRepository<User,Long> {

	
	@Query("SELECT u.role from User u WHERE u.emailAddres = :emailAddres")
	String findRoleByUSerName(String emailAddres);
	
	@Query("SELECT u.password from User u WHERE u.emailAddres = :emailAddres")
	String findPasswordByUsername(String emailAddres);
	
	boolean existsByEmailAddres(String email);
	
	Optional<User> findByEmailAddres(String email);
	
	User findTopByOrderByIdDesc();
	
}


