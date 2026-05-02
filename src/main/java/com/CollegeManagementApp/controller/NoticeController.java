package com.CollegeManagementApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CollegeManagementApp.Entities.Notice;
import com.CollegeManagementApp.service.NoticeService;

@RestController
@RequestMapping("/notice")
@CrossOrigin(origins="*")
public class NoticeController {

	@Autowired
	private NoticeService noticeService;
	
	@PostMapping
	public ResponseEntity<String> postNotice(@RequestBody Notice notice) {
		return ResponseEntity.ok(noticeService.postNotice(notice));
	}
	
	@GetMapping
	public ResponseEntity<List<Notice>> fetchAllNotice(){
		return ResponseEntity.ok(noticeService.fetchAllNotice());
	}
}
