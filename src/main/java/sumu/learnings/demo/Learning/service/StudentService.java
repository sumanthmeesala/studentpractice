package sumu.learnings.demo.Learning.service;

import org.springframework.stereotype.Component;

import sumu.learnings.demo.Learning.controller.StudentControlleer;
import sumu.learnings.demo.Learning.entity.Student;

import java.util.List;

@Component
public class StudentService {

//	StudentControlleer studentControlleer;
	
	public String saveStudent(Student student, boolean flag) {
		List<Integer> list = List.of(1, 2, 3, 5);
		if (flag) {
			list.add(10);
		}
		System.out.println(list);
//		studentControlleer.createStudent(student);
		student.toString();
		System.out.println("student we got in student service is " + student);
		return "Welcome";
	}

}
