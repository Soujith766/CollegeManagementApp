package com.CollegeManagementApp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.DTO.StudentDto;
import com.CollegeManagementApp.Entities.Parent;
import com.CollegeManagementApp.Entities.Student;
import com.CollegeManagementApp.Entities.User;
import com.CollegeManagementApp.exception.ParentNotFoundException;
import com.CollegeManagementApp.exception.StudentNotFoundException;
import com.CollegeManagementApp.exception.UserNotFoundException;
import com.CollegeManagementApp.repo.IParentRepo;
import com.CollegeManagementApp.repo.IStudentRepo;
import com.CollegeManagementApp.repo.IUserRepo;

@Service
public class StudentService {
  
	private static final Logger logger=Logger.getLogger(StudentService.class.getName());
	
	@Autowired
	private IStudentRepo studentrepo; 
	
	@Autowired
	private ParentService parentService;
	
	@Autowired
	private IUserRepo userRepo ;
	
	@Autowired
	private IParentRepo parentRepo;	
	
	public String addStudent(Student student, Long user_id, Long parent_id) {
	
		logger.info("Saving a Student...");
	     User user=userRepo.findById(user_id).orElseThrow(()->new UserNotFoundException("User Type not found..."));
	     Parent parent=parentRepo.findById(parent_id).orElseThrow(()->new ParentNotFoundException("Parent not found..."));
         student.setUser(user);
         student.setGuardian(parent);
		studentrepo.save(student);
		logger.info("Successfully saved");
		return "Successfully saved with id"+student.getId();
	}
	
	public StudentDto fetchStudnetById(Long id) {
		logger.info("Fetching a student by id");
		Student student = studentrepo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with given id"+id));
		StudentDto dto=new StudentDto(
				student.getId(),
				student.getName(),
				student.getStandard(),
				student.getGuardian().getId(),
				student.getCourse().getId()
				
				);
		return dto;
	}
	 
	public List<Student> fetchAllStudents(){
		logger.info("Fetching all students...");
		return studentrepo.findAll();
	}
	
	public String deleteStudentById(Long id) {
		logger.info("Deleting student with id"+id);
		Student student = studentrepo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with given id"+id));
		studentrepo.delete(student);
		logger.info("Deleted successfully..");
		return "Student is deleted With given id"+id;
	}
	public Parent fetchParentById(Long id) {
		Student student = studentrepo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with given id"+id));
		return parentService.fetchParentById(student.getGuardian().getId());
	}
	public Map<String,Object> updateStudent(Long id,Student updatedStudent){
		logger.info("Updating student with id"+id);
		Student existingStudent = studentrepo.findById(id).orElseThrow(()->new StudentNotFoundException("Student is not found with given id"+id));
	    
		if(updatedStudent.getGuardian()!=null) {
			parentService.updateParent(existingStudent.getGuardian().getId(),updatedStudent.getGuardian());
		}
		existingStudent.setName(updatedStudent.getName());
		existingStudent.setStandard(updatedStudent.getStandard());
		
		
		Map<String,Object> result=new HashMap<>();
		result.put("msg","Successfully updated with below information");
		result.put("updatedStudent",existingStudent);
		return result;
	}
	
	public List<StudentDto> fetchAllStudentsByCourseId(Long id){
		List<Student> student = studentrepo.findByCourse_Id(id);
		List<StudentDto> list=new ArrayList<>();
		
		for(int i=0;i<student.size();i++) {
		 StudentDto dto=new StudentDto();	
		 dto.setId(student.get(i).getId());
		 dto.setName(student.get(i).getName());
		 list.add(dto);
		}
		 return list;
		
	}
}

