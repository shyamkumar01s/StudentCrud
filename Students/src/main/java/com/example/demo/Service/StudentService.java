package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository repo;
	
	public Student addStudent(Student student) {
		return repo.save(student);
	} 
	
	
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	
	public Student getStudentByID(int id) {
		return repo.findById(id).orElse(null);
	}
	
	
	public Student updateStudent(int id,Student student) {
		
		Student old = repo.findById(id).orElse(null);
		if(old!=null) {
		
		old.setStudentName(student.getStudentName());
		old.setAge(student.getAge());
		old.setMarks(student.getMarks());
		 return repo.save(old);
		}
		return null;
	}
	
	public String deleteStudent(int id) {
        repo.deleteById(id);
        return "Student deleted with id: " + id;
    }
}
