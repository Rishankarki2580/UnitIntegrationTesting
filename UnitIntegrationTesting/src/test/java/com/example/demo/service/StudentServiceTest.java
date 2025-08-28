package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.assertj.core.util.Arrays;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
	
	@Mock
	private StudentRepository studentRepository;
	
	@InjectMocks
	private StudentService studentService;
	
	@Test
	void testGetAllStudents() {
		Student student1 = new Student();
		student1.setName("Rishan");
		student1.setEmail("rishankarki2580@gmail.com");
		
		Student student2 = new Student();
		student2.setName("Karki");
		student2.setEmail("karkirishan1999@gmail.com");
		
		List<Student> students = Arrays.asList(student1, student2);
		
		when(studentRepository.findAll()).thenReturn(students);
		
		List<Student> result = studentService.getAllStudents();
		
		assertEquals(2, result.size());
		
		verify(studentRepository, times(1)).findAll();
	}
	
	@Test
	void testGetStudentById() {
		
		Student student = new Student();
		student.setId(1L);
		student.setName("Rishan");
		student.setEmail("rishankarki2580@gmail.com");
		
		when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
		
		Optional<Student> result = studentService.getStudentById(1L);
				
		assertEquals("Rishan Karki", result.get().getName());
		assertEquals("rishankarki2580@gmail.com", result.get().getEmail());
		verify(studentRepository, times(1)).findById(1L);
		
		
	}

}
