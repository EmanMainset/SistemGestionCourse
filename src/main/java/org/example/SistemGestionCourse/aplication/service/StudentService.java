package org.example.SistemGestionCourse.aplication.service;

import org.example.SistemGestionCourse.domain.model.StudentModel;

import java.util.List;

public interface StudentService {

    StudentModel create(StudentModel student);

    StudentModel findById(Long id);

    List<StudentModel> findAll();

    StudentModel update(Long id, StudentModel student);

    void delete(Long id);
}
