package com.viniciiiusdev.gradebookapi.controller;

import com.viniciiiusdev.gradebookapi.dto.GradeNewScoreRecord;
import com.viniciiiusdev.gradebookapi.dto.GradeRecord;
import com.viniciiiusdev.gradebookapi.entity.Grade;
import com.viniciiiusdev.gradebookapi.service.GradeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RequestMapping("/grade")
@RestController
public class GradeController {
    private final GradeService gradeService;
    public GradeController(GradeService gradeService){this.gradeService = gradeService;}

    @GetMapping("/{studentId}")
    public List<Grade> getGradeById(@PathVariable Long studentId){
        return gradeService.getGrade(studentId);
    }
    @PostMapping
    public Grade addGrade(@Valid @RequestBody GradeRecord grade){
        return gradeService.addGrade(grade);
    }
    @PatchMapping("/{gradeId}")
    public void modifyGrade(@PathVariable Long gradeId, @RequestBody GradeNewScoreRecord request){
        gradeService.modifyGrade(gradeId, request.newScore());
    }
}
