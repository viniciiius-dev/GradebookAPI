package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.dto.StudentRecord;
import com.viniciiiusdev.gradebookapi.entity.Student;

import java.util.List;

public interface StudentService {
    Student saveStudent(StudentRecord request);
    List<Student> fetchAllStudents();
    Student getStudentById(Long Id);
    void updateStudentName(String newName, Long id);
    void updateStudentEmail(String newEmail, Long id);
    void deleteStudentById(Long id);
//
}
