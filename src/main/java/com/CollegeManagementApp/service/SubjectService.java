package com.CollegeManagementApp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CollegeManagementApp.DTO.SubjectDto;
import com.CollegeManagementApp.Entities.Subject;
import com.CollegeManagementApp.exception.SubjectNotFoundException;
import com.CollegeManagementApp.repo.ISubjectRepo;

@Service
public class SubjectService {
      
	private static final Logger logger=Logger.getLogger(SubjectService.class.getName());
	
	@Autowired
	private ISubjectRepo subjectRepo;
	
	@Autowired
	private DepartmentService deptService;
	
	@Autowired
	private IFacultyService facultyService;
	
	public String addSubject(Subject subject){
		logger.info("Saving a new Subject..");
	
		 subjectRepo.save(subject);	
		 return "Subject added successfully..";
	}
	
	public Subject findSubjectById(Long id) {
		logger.info("fetching subject info by id"+id);
		return subjectRepo.findById(id).orElseThrow(()->new SubjectNotFoundException("Subject not found with given id"+id));	
	}
	public List<Subject> fetchAllSubjects()
        {    logger.info("Fetching all Subjects information");
		     return subjectRepo.findAll();
		}
    public String deleteSubjectById(Long id) {
    	logger.info("Deleting subject by its id");
    	subjectRepo.findById(id).orElseThrow(()->new SubjectNotFoundException("Subject not found with given id"+id));
        subjectRepo.deleteById(id);	
        logger.info("Successfully deleted with given id"+id);
        return "Successfully deleted with given id"+id;
    }
	
    public Map<String,Object> updateSubject(Long id,Subject updatedSubject){
    	Subject existingSubject = subjectRepo.findById(id).orElseThrow(()->new SubjectNotFoundException("Subject not found with given id"+id));
    	existingSubject.setSubject(updatedSubject.getSubject());
    	
//    	if(updatedSubject.getSubject()!=null) {
//    		deptService.updateDeptByid(existingSubject.getSubject().ge,updatedSubject.getDepartment());
//    	}
    	if(updatedSubject.getFaculty()!=null) {
    		facultyService.updateFaculty(existingSubject.getFaculty().getId(),updatedSubject.getFaculty());
    	}
    	
    	Map<String,Object> result=new HashMap<>();
    	result.put("msg","Successfully update with information");
    	result.put("updatedSubject",existingSubject);
    	return result;
    }
    
    public String updateFacultyForSubject(Long facultyId, Long subjectId) {
    	
    	subjectRepo.updateFacultyBySubjectId(facultyId, subjectId);
    	return "Successfully updated with faculty id :";
    }
	
    public List<SubjectDto> getAllSubjectByCourse(Long id){
    	
    	List<SubjectDto> list=new ArrayList<>();
    	List<Subject> subject = subjectRepo.findByCourse_Id(id);
    	for(int i=0;i<subject.size();i++) {
    		SubjectDto dto=new SubjectDto();
    		dto.setId(subject.get(i).getId());
    		dto.setSubject(subject.get(i).getSubject());
    		list.add(dto);
    	}
    	return list;
    }
}
