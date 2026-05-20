package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.database.Grade;
import com.viniciiiusdev.gradebookapi.database.Student;
import com.viniciiiusdev.gradebookapi.repository.GradeRepository;
import com.viniciiiusdev.gradebookapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeImplementation implements GradeService {
    @Autowired
    private StudentService studentService;
    @Autowired
    private GradeRepository gradeRepository;

    @Override
    public List<Grade> getGrade(Long id){
        return gradeRepository.findByStudentStudentid(id);
    }

    @Override
    public void addGrade(Grade grade){
        Long studentId = grade.getStudentid();
        if (studentId == null){
            throw new IllegalArgumentException("Student ID must not be null.");
        }
        Student student = studentService.getStudentById(studentId);
        grade.setStudentid(student.getid());

        grade.setStudent(student);

        gradeRepository.saveAndFlush(grade);


    }

}
