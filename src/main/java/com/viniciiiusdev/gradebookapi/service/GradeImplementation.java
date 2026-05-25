package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.database.Grade;
import com.viniciiiusdev.gradebookapi.database.Student;
import com.viniciiiusdev.gradebookapi.repository.GradeRepository;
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
        if (!((grade.getScore() <= 10)&&(grade.getScore() >= 0))){
            throw new IllegalArgumentException("Score needs to be between 0 and 10.");
        }
        Student student = studentService.getStudentById(studentId);
        grade.setStudentid(student.getid());

        grade.setStudent(student);

        gradeRepository.saveAndFlush(grade);

    }
    @Override
    public void modifyGrade(Long gradeId, Double newScore){
        Grade grade = gradeRepository.findById(gradeId).orElseThrow(() -> new IllegalArgumentException("Grade with ID " + gradeId + " not found."));
        if (!((newScore <= 10) && (newScore >= 0))){
            throw new IllegalArgumentException("Grade needs to be between 0 and 10.");
        }

        grade.setScore(newScore);
        gradeRepository.saveAndFlush(grade);
    }

}
