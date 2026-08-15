package org.example.SistemGestionCourse.aplication.service;

import org.example.SistemGestionCourse.domain.model.Enrollment;

import java.util.List;

public interface EnrollmentService {

    Enrollment create(Long studentId, Long courseId);

    Enrollment findById(Long id);

    List<Enrollment> findAll();

    Enrollment cancel(Long id);

    void delete(Long id);
}
