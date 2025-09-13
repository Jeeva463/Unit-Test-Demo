package com.testcase.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testcase.dto.StudentDto;
import com.testcase.entity.Student;
import com.testcase.service.StudentService;


@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
    StudentService studentService;

    @PostMapping("post")
    public String save(@RequestBody Student student) {
        studentService.save(student);
        return "Success";
    }

    @PostMapping("/save")
	public StudentDto post(@RequestBody StudentDto studentDto) {
		return studentService.post(studentDto);
		
		}
    
    @PostMapping("/saveall")
	public String postAll(@RequestBody List<StudentDto>studentDto) {
		studentService.postAll(studentDto);
		return "Success";
		
	}
    
    @GetMapping("/getall")
	public List<Student>getAll(){

		return studentService.getAll();
	}
    
    @GetMapping("/get")
	public List<StudentDto>get(){

		return studentService.get();
	}
    
    @GetMapping("/getbyid/{id}")
	public Optional<Student> getByid(@PathVariable long id) {

		return studentService.getByid(id);
	}
    
    @GetMapping("/getid/{id}")
	public StudentDto getId(@PathVariable long id) {

		return studentService.getId(id);
	}
    
    @PutMapping("/put/{id}")
	public String put(@PathVariable long id,@RequestBody Student studentDetails) {
		studentService.put(id,studentDetails);
		return "data updated";
	}
    
    @PutMapping("/putdetails/{id}")
	public String putdetails(@PathVariable long id,@RequestBody StudentDto studentDto) {
		studentService.putdetails(id,studentDto);
		return "data updated";
	}
    
    @DeleteMapping("/delete/{id}")
	public String deleteDetails(@PathVariable long id) {
		 studentService.deleteDetails(id);
		return "data deleted";
	}
}
