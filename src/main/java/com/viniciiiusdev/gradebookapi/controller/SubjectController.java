package com.viniciiiusdev.gradebookapi.controller;

import com.viniciiiusdev.gradebookapi.database.Subject;
import com.viniciiiusdev.gradebookapi.service.SubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subject")
public class SubjectController {
    private final SubjectService subjectService;
    public SubjectController(SubjectService subjectService){
        this.subjectService = subjectService;
    }
    @GetMapping
    public List<Subject> getSubjects(){
        return subjectService.getSubjects();
    }

}
