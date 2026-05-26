package com.viniciiiusdev.gradebookapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Set;

@Entity
@Table(name = "student")
public class Student {
    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long studentid;
    @NotBlank(message = "Name must not be blank")
    private String name;
    @NotBlank(message = "Email must not be blank.")
    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}", message = "Email must be lowercase, contain valid characters, and end with a 2 or 3-letter extension (e.g., .com).")
    private String email;


    public Student() {}

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @OneToMany(mappedBy = "student", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private Set<Grade> grades;


    public Long getId(){
        return this.studentid;
    }
    public String getName(){
        return this.name;
    }

    public String getEmail(){
        return this.email;
    }

    public void setName(String newName){
        this.name = newName;
    }

    public void setEmail(String newEmail){
        this.email = newEmail;
    }

}
