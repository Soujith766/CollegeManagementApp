package com.CollegeManagementApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CollegeManagementApp.Entities.Notice;

public interface INoticeRepo extends JpaRepository<Notice, Long> {

}
