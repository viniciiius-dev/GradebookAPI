package com.viniciiiusdev.gradebookapi.controller;

import com.viniciiiusdev.gradebookapi.dto.GradeNewScoreRecord;
import com.viniciiiusdev.gradebookapi.dto.GradeRecord;
import com.viniciiiusdev.gradebookapi.dto.UpdateEmailRecord;
import com.viniciiiusdev.gradebookapi.dto.UpdateNameRecord;
import com.viniciiiusdev.gradebookapi.entity.Grade;
import com.viniciiiusdev.gradebookapi.entity.Student;
import com.viniciiiusdev.gradebookapi.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;
    private final GradeService gradeService;
    public StudentController(StudentService studentService, GradeService gradeService){
        this.studentService = studentService;
        this.gradeService = gradeService;
    }

    @GetMapping
    public List<Student> fetchStudents(){
        return studentService.fetchAllStudents();
    }

    @GetMapping("/{id}")
    public Student fetchStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
    }

    @PostMapping
    public Student addStudent(@Valid @RequestBody Student student){
        return studentService.saveStudent(student);
    }

    @PatchMapping("/{id}/name")
    public void updateStudentNameById(@PathVariable Long id, @Valid @RequestBody UpdateNameRecord request){
        studentService.updateStudentName(request.name(), id);
    }
    @PatchMapping("/{id}/email")
    public void updateStudentEmailById(@PathVariable Long id, @Valid @RequestBody UpdateEmailRecord request){
        studentService.updateStudentEmail(request.email(), id);
    }
    // GRADES SECTION
    @GetMapping("/{studentId}/grade")
    public List<Grade> getGradeById(@PathVariable Long studentId){
        return gradeService.getGrade(studentId);
    }
    @PostMapping("/grade")
    public Grade addGrade(@RequestBody GradeRecord grade){
        return gradeService.addGrade(grade);
    }
    @PatchMapping("/{gradeId}/grade")
    public void modifyGrade(@PathVariable Long gradeId, @RequestBody GradeNewScoreRecord request){
        gradeService.modifyGrade(gradeId, request.newScore());
    }
}



