package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.database.Grade;

import java.util.List;

public interface GradeService {
    List<Grade> getGrade(Long id);
    void addGrade(Grade grade);
    void modifyGrade(Long gradeId, Double newScore);

}
