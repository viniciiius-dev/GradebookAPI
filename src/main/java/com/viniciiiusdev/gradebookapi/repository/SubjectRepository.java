package com.viniciiiusdev.gradebookapi.repository;

import com.viniciiiusdev.gradebookapi.database.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
