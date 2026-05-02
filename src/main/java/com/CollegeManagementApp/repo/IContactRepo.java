package com.CollegeManagementApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Contact;

public interface IContactRepo extends JpaRepository<Contact, Long> {

}
