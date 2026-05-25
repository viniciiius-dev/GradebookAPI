package com.viniciiiusdev.gradebookapi.database;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String subject;
    private double score;

    public Grade(){}

    public Grade(Long id, String subject, Double score){
        this.id = id;
        this.subject = subject;
        this.score = score;
    }
    @ManyToOne
    @JoinColumn(name = "studentid", nullable = false)
    @JsonIgnore
    private Student student;

    @Transient
    private Long studentid;

    @JsonProperty("studentid")
    public long getStudentIdForJson(){
        return (student != null) ? student.getid() : null;
    }
    @ManyToOne
    @JoinColumn(name="subjectName")
    private Subject subjectEntity;

    public Long getId(){return id;}
    public double getScore(){return score;}
    public String getSubject(){return subject;}
    public void setSubject(String newSubject){subject = newSubject;}
    public void setScore(double newScore){score = newScore;}

    public Long getStudentid(){return studentid;}
    public void setStudentid(Long id){studentid = id;}

    public Student getStudent(){return this.student;}
    public void setStudent(Student student){this.student = student;}


}
