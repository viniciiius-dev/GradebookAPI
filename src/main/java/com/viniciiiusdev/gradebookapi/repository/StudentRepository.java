package com.viniciiiusdev.gradebookapi.repository;

import com.viniciiiusdev.gradebookapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {
}
