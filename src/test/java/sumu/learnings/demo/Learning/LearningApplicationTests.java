package sumu.learnings.demo.Learning;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import sumu.learnings.demo.Learning.entity.Student;
import sumu.learnings.demo.Learning.service.StudentService;

@SpringBootTest
class LearningApplicationTests {

	private StudentService studentService;

	@BeforeEach
	public void init() {
		MockitoAnnotations.initMocks(this);
		studentService = new StudentService();
	}

	@Test
	public void testMethodFalse() {
		Student student = new Student();
		String value = studentService.saveStudent(student, false);
		Assertions.assertEquals("Welcome", value);
	}

	@Test
	public void testMethodTrue() {
		Student student = new Student();
		try {
			String value = studentService.saveStudent(student, true);
		} catch (Exception exception) {
			System.out.println("jhvdjfh");
		}

	}

	@Test
	void contextLoads() {
	}

}
