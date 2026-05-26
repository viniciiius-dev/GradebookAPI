package com.viniciiiusdev.gradebookapi.service.implementation;

import com.viniciiiusdev.gradebookapi.dto.GradeRecord;
import com.viniciiiusdev.gradebookapi.entity.Grade;
import com.viniciiiusdev.gradebookapi.entity.Student;
import com.viniciiiusdev.gradebookapi.entity.Subject;
import com.viniciiiusdev.gradebookapi.repository.GradeRepository;
import com.viniciiiusdev.gradebookapi.service.GradeService;
import com.viniciiiusdev.gradebookapi.service.StudentService;
import com.viniciiiusdev.gradebookapi.service.SubjectService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeServiceImpl implements GradeService {
    private final StudentService studentService;
    private final GradeRepository gradeRepository;
    private final SubjectService subjectService;
    public GradeServiceImpl(StudentService studentService, GradeRepository gradeRepository, SubjectService subjectService){
        this.studentService = studentService;
        this.gradeRepository = gradeRepository;
        this.subjectService = subjectService;
    }


    @Override
    public List<Grade> getGrade(Long id){
        return gradeRepository.findByStudentStudentid(id);
    }

    @Override
    public Grade addGrade(GradeRecord gradeRecord){
        Grade grade = new Grade(gradeRecord.subjectId(), gradeRecord.score(), gradeRecord.studentId());
        Student student = studentService.getStudentById(gradeRecord.studentId());
        Subject subject = subjectService.getSubjectById(gradeRecord.subjectId());

        try{
            grade.setStudent(student);
            grade.setSubjectEntity(subject);

            gradeRepository.saveAndFlush(grade);
            return grade;
        }
        catch (DataIntegrityViolationException exception) {
            throw new IllegalArgumentException("Student with ID " + gradeRecord.studentId() + " already has a grade in subject " + subject.getSubject_name());
        }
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
