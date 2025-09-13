package com.testcase.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.testcase.dto.StudentDto;
import com.testcase.entity.Student;
import com.testcase.repository.StudentRepository;


@Service
public class StudentService {

	@Autowired
    StudentRepository studentRepository;

    public void save(Student student) {
        studentRepository.save(student);

    }

	public StudentDto post(StudentDto studentDto) {
		Student student = new Student();
		student.setStudentName(studentDto.getStudentName());
		student.setStudentGender(studentDto.getStudentGender());
		student.setStudentAge(studentDto.getStudentAge());
		studentRepository.save(student);
		return studentDto;
	}
	
	public void postAll(List<StudentDto> studentDto) {
		
		studentDto.stream().forEach(dto->{
			Student student=new Student();
			
			student.setStudentName(dto.getStudentName());
			student.setStudentAge(dto.getStudentAge());
			student.setStudentGender(dto.getStudentGender());
			studentRepository.save(student);
		});
				
	}
	
	public List<Student> getAll() {
		return studentRepository.findAll();
	}

	public List<StudentDto> get() {
		List<StudentDto>studentList=new ArrayList<StudentDto>();
		List<Student>student=studentRepository.findAll();
		student.stream().forEach(studentLoop->{
			StudentDto dto=new StudentDto();
			dto.setId(studentLoop.getId());
			dto.setStudentName(studentLoop.getStudentName());
			dto.setStudentAge(studentLoop.getStudentAge());
			dto.setStudentGender(studentLoop.getStudentGender());
			studentList.add(dto);
		});
		return studentList;
	}
	
	public Optional<Student> getByid(long id) {
		return studentRepository.findById(id);
	}
	
	public StudentDto getId(long id) {
		Optional<Student> optionalData=studentRepository.findById(id);
		Student student=optionalData.get();
		StudentDto dto=new StudentDto();
		dto.setId(student.getId());
		dto.setStudentAge(student.getStudentAge());
		dto.setStudentGender(student.getStudentGender());
		dto.setStudentName(student.getStudentName());
		return dto;
	}
	
	public void put(long id,Student studentDetails) {
		Optional<Student> optionalData = studentRepository.findById(id);
		
		if(optionalData.isPresent()) {
			Student details = optionalData.get();
			details.setStudentName(studentDetails.getStudentName());
			details.setStudentGender(studentDetails.getStudentGender());
			details.setStudentAge(studentDetails.getStudentAge());
		studentRepository.save(details);
		}else {
	        throw new RuntimeException("Student not found with id " + id);
	    }
	}
	
	public void putdetails(long id,StudentDto studentDto) {
		Optional<Student> optionalData=studentRepository.findById(id);
		
		if(optionalData.isPresent()) {
		Student student=optionalData.get();
		student.setStudentName(studentDto.getStudentName());
		student.setStudentAge(studentDto.getStudentAge());
		student.setStudentGender(studentDto.getStudentGender());
		studentRepository.save(student);
		}else {
	        throw new RuntimeException("Student not found with id " + id);
	    }
	}
	
	public void deleteDetails(long id) {
		 studentRepository.deleteById(id);
	}
}
