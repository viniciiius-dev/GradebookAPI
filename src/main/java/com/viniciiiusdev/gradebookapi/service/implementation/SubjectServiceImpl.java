package com.viniciiiusdev.gradebookapi.service.implementation;

import com.viniciiiusdev.gradebookapi.entity.Subject;
import com.viniciiiusdev.gradebookapi.repository.SubjectRepository;
import com.viniciiiusdev.gradebookapi.service.SubjectService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {
    private final SubjectRepository subjectRepository;
    public SubjectServiceImpl(SubjectRepository subjectRepository){
        this.subjectRepository = subjectRepository;
    }

    public List<Subject> getSubjects(){
       return subjectRepository.findAll();
    }
    public Subject getSubjectById(Long id){
//        return subjectRepository.findBySubjectid(id);
        return subjectRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Id does not exist"));
    }
}
