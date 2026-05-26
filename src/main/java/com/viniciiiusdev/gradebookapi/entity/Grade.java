package com.viniciiiusdev.gradebookapi.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "grade", uniqueConstraints = { @UniqueConstraint(columnNames = {"subject_id", "studentid"})})
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Transient
    private Long subjectid;

    private double score;

    public Grade(){}

    @ManyToOne
    @JoinColumn(name = "studentid", nullable = false)
    @JsonIgnore
    private Student student;

    @Transient
    private Long studentid;

    public Grade(Long subjectid, Double score, Long studentid){
        this.subjectid = subjectid;
        this.score = score;
        this.studentid = studentid;
    }
    @JsonProperty("studentid")
    public long getStudentIdForJson(){
        return (student != null) ? student.getId() : null;
    }

    @ManyToOne
    @JoinColumn(name="subject_id")
    private Subject subjectEntity;

    public void setSubjectEntity(Subject subjectEntity){
        this.subjectEntity = subjectEntity;
    }
    public Subject getSubjectEntity(){
        return this.subjectEntity;
    }

    public Long getId(){return id;}

    public double getScore(){return score;}
    public void setScore(double newScore){score = newScore;}

    public Long getStudentid(){return studentid;}
    public void setStudentid(Long id){studentid = id;}

    public Student getStudent(){return student;}
    public void setStudent(Student student){this.student = student;}
    @JsonIgnore
    public Long getSubjectid(){return subjectid;}
    public void setSubjectid(Long subjectid){this.subjectid = subjectid;}


}
