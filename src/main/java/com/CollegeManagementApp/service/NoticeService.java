package com.CollegeManagementApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.Entities.Notice;
import com.CollegeManagementApp.repo.INoticeRepo;

@Service
public class NoticeService {
 
	@Autowired
	private INoticeRepo noticeRepo;
	
	public String postNotice(Notice notice) {
		noticeRepo.save(notice);
		return "Notice Saved Sucessfully";
	}
	
	public List<Notice> fetchAllNotice() {
	
		return noticeRepo.findAll();
	}
}
