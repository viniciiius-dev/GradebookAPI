package com.viniciiiusdev.gradebookapi.repository;

import com.viniciiiusdev.gradebookapi.database.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudentStudentid(Long studentId);
}
