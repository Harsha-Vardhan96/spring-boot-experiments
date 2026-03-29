package com.example.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // Create
    public Student addStudent(Student student) {
        return repo.save(student);
    }

    // Read
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // Update
    public Student updateStudent(Long id, Student newStudent) {
        Student s = repo.findById(id).orElseThrow();

        s.setName(newStudent.getName());
        s.setEmail(newStudent.getEmail());
        s.setCourse(newStudent.getCourse());

        return repo.save(s);
    }

    // Delete
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}