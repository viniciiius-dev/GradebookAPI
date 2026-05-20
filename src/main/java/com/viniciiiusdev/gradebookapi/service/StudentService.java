package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.database.Student;

import java.util.List;

public interface StudentService {
    Student saveStudent(Student student);
    List<Student> fetchAllStudents();
    Student getStudentById(Long Id);
    Student updateStudentName(String newName, Long id);
    Student updateStudentEmail(String newEmail, Long id);
    void deleteStudentById(Long id);
//
}
