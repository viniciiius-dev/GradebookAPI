package com.viniciiiusdev.gradebookapi.controller;

import com.viniciiiusdev.gradebookapi.dto.*;
import com.viniciiiusdev.gradebookapi.entity.Student;
import com.viniciiiusdev.gradebookapi.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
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
    public Student addStudent(@Valid @RequestBody StudentRecord request){
        return studentService.saveStudent(request);
    }

    @PatchMapping("/{id}/name")
    public void updateStudentNameById(@PathVariable Long id, @Valid @RequestBody UpdateNameRecord request){
        studentService.updateStudentName(request.name(), id);
    }
    @PatchMapping("/{id}/email")
    public void updateStudentEmailById(@PathVariable Long id, @Valid @RequestBody UpdateEmailRecord request){
        studentService.updateStudentEmail(request.email(), id);
    }

}



