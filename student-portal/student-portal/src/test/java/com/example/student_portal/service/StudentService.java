package com.example.studentportal.service;

import java.util.List;
import java.util.Optional;

import com.example.studentportal.model.Student;

public interface StudentService {
    List<Student> getAllStudents();
    Optional<Student> getStudentById(Long id);
    Student saveStudent(Student student);
    void deleteStudent(Long id);
}