package sumu.learnings.demo.Learning.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class Student {
	
	private String name;
	private int age;
	private String address;
}
