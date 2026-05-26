package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.dto.GradeRecord;
import com.viniciiiusdev.gradebookapi.entity.Grade;

import java.util.List;

public interface GradeService {
    List<Grade> getGrade(Long id);
    Grade addGrade(GradeRecord grade);
    void modifyGrade(Long gradeId, Double newScore);

}
