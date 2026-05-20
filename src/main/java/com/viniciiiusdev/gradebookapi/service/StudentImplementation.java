package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.database.Student;
import com.viniciiiusdev.gradebookapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentImplementation implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.saveAndFlush(student);
    }

    @Override
    public List<Student> fetchAllStudents() {
        return studentRepository.findAll();
    }
    
    @Override
    public Student getStudentById(Long Id){
        return studentRepository.findById(Id).orElseThrow(() -> new IllegalArgumentException("Student with ID "+ Id + " does not exists."));
    }
    @Override
    public void deleteStudentById(Long Id){
        studentRepository.deleteById(Id);
    }

    @Override
    public Student updateStudentName(String newName, Long id){
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student with ID " + id + " not found"));
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be null");
        }
        student.setName(newName);
        System.out.println(newName);
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudentEmail(String newEmail, Long id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with ID " + id + " not found"));
        if (newEmail == null || newEmail.isBlank()){
            throw new IllegalArgumentException("Email cannot be null");
        }

        student.setEmail(newEmail);
        return studentRepository.save(student);
    }
}


