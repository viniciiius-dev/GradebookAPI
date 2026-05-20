package com.viniciiiusdev.gradebookapi.controller;

import com.viniciiiusdev.gradebookapi.database.Grade;
import com.viniciiiusdev.gradebookapi.database.Student;
import com.viniciiiusdev.gradebookapi.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    StudentService studentService;
    @Autowired
    GradeService gradeService;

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
    public Student addStudent(@RequestBody Student student){
        return studentService.saveStudent(student);
    }

    @PatchMapping("/{id}/name")
    public void updateStudentNameById(@PathVariable Long id, @RequestBody UpdateNameRecord request){
        studentService.updateStudentName(request.name(), id);
    }
    @PatchMapping("/{id}/email")
    public void updateStudentEmailById(@PathVariable Long id, @RequestBody UpdateEmailRecord request){
        studentService.updateStudentEmail(request.email(), id);
    }
    // GRADES SECTION
    @GetMapping("/grades/{studentid}")
    public List<Grade> getGradeById(@PathVariable Long studentid){
        return gradeService.getGrade(studentid);
    }
    @PostMapping("/grades/add")
    public void addGrade(@RequestBody Grade grade){
        gradeService.addGrade(grade);
    }
    @PatchMapping("/grades/{gradeId}")
    public void modifyGrade(@PathVariable Long gradeId, @RequestBody GradeIdRecord request){
        gradeService.modifyGrade(gradeId, request.newScore());
    }
}



