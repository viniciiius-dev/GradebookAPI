package com.viniciiiusdev.gradebookapi.database;

import jakarta.persistence.*;

@Entity
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectId;
    private String subjectName;

    public Subject(){}

    public Subject(String subjectName){
        this.subjectName = subjectName;
    }

    public Long getId(){
        return subjectId;
    }

    public String getSubjectName(){return subjectName;}

    public void setSubjectName(String newName){
        this.subjectName = newName;
    }

}
