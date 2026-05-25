package com.viniciiiusdev.gradebookapi.service;

import com.viniciiiusdev.gradebookapi.database.Subject;
import com.viniciiiusdev.gradebookapi.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectImplementation implements SubjectService {
    private final SubjectRepository subjectRepository;
    public SubjectImplementation(SubjectRepository subjectRepository){
        this.subjectRepository = subjectRepository;
    }

    public List<Subject> getSubjects(){
       return subjectRepository.findAll();
    }
}
