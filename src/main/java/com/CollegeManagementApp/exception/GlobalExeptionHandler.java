package com.CollegeManagementApp.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExeptionHandler {

	@ExceptionHandler(DepartmentNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleDepartmentNotFoundException(DepartmentNotFoundException ex,WebRequest request){
		
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(FacultyNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleFacultyNotFoundException(FacultyNotFoundException ex,WebRequest request){
		
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<ErrorDetails>(error,HttpStatus.NOT_FOUND);
		}
	@ExceptionHandler(ParentNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleParentNotFoundException(ParentNotFoundException ex,WebRequest request){
		
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleStudentNotFoundException(StudentNotFoundException ex,WebRequest request){
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(SubjectNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleSubjectNotFoundException(SubjectNotFoundException ex,WebRequest request){
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(CourseNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleCourseNotFoundException(CourseNotFoundException ex, WebRequest request){
		
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(), ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<ErrorDetails>(error, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(AttendenceNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleAttendenceNotFoundException(AttendenceNotFoundException ex, WebRequest request){
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(), ex.getMessage(), request.getDescription(false));
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(ContactNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleContactNotFoundException(ContactNotFoundException ex,WebRequest request){
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(), ex.getMessage(),request.getDescription(false));
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}
}
