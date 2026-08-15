package org.example.SistemGestionCourse.domain.repository;

import org.example.SistemGestionCourse.domain.model.StudentModel;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    StudentModel save(StudentModel student);
    Optional<StudentModel> findById(Long id);
    List<StudentModel> findAll();
    StudentModel update(StudentModel student);
    void deleteById(Long id);
}

