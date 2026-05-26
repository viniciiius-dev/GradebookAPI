package com.viniciiiusdev.gradebookapi.entity;

import jakarta.persistence.*;

@Entity
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectid;

    @Column(unique = true)
    private String subject_name;

    public Subject(){}

    public Subject(String subject_name){
        this.subject_name = subject_name;
    }

    public Long getId(){
        return subjectid;
    }


    public String getSubject_name(){return subject_name;}

    public void setSubject_name(String newName){
        this.subject_name = newName;
    }


}
