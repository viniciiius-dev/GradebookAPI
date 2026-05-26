package com.viniciiiusdev.gradebookapi.service.implementation;

import com.viniciiiusdev.gradebookapi.entity.Student;
import com.viniciiiusdev.gradebookapi.repository.StudentRepository;
import com.viniciiiusdev.gradebookapi.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Override
    public Student saveStudent(Student student) {
        if ((student.getName() == null) || (student.getName().isBlank())){
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if ((student.getEmail() == null) || (student.getEmail().isBlank())){
            throw new IllegalArgumentException("Email cannot be null or blank");
        }
        return studentRepository.saveAndFlush(student);
    }

    @Override
    public List<Student> fetchAllStudents() {
        return studentRepository.findAll();
    }
    
    @Override
    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student with ID "+ id + " does not exists."));
    }
    @Override
    public void deleteStudentById(Long id){
        getStudentById(id);
        studentRepository.deleteById(id);
    }


    @Override
    public void updateStudentName(String newName, Long id){
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student with ID " + id + " not found"));

        student.setName(newName);
        System.out.println(newName);
        studentRepository.save(student);
    }

    @Override
    public void updateStudentEmail(String newEmail, Long id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with ID " + id + " not found"));

        student.setEmail(newEmail);
        studentRepository.save(student);
    }
}


