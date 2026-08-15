package org.example.SistemGestionCourse.aplication.service;

import org.example.SistemGestionCourse.domain.model.Course;

import java.util.List;

public interface CourseService {

    Course create(Course course);

    Course findById(Long id);

    List<Course> findAll();

    Course update(Long id, Course course);

    void delete(Long id);
}