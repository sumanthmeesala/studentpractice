package sumu.learnings.demo.Learning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import sumu.learnings.demo.Learning.entity.Student;
import sumu.learnings.demo.Learning.service.StudentService;

@RestController
public class StudentControlleer {
	
	@Autowired
	private StudentService studentService;


	@Value("${spring.value1}")
	private String value;

	@GetMapping("/")
	public String getMethod() {
		return "Hello World!";
	}
	
	@GetMapping("/hbj")
	public String gethtfvgjh() {
		System.out.println(value + " ");
		return "Welcome!";
	}
	
	@PostMapping("/save")
	public String createStudent(@RequestBody Student student) {
//		studentService.saveStudent(student, false);
		return "";
	}

}
