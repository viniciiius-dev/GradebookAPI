package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.entity.Subject;

import java.util.List;

public interface SubjectService {
    List<Subject> getSubjects();
    Subject getSubjectById(Long id);
}
