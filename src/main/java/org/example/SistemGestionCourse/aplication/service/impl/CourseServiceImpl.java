package org.example.SistemGestionCourse.aplication.service.impl;

import org.example.SistemGestionCourse.aplication.service.CourseService;
import org.example.SistemGestionCourse.domain.exception.CourseNotFoundException;
import org.example.SistemGestionCourse.domain.exception.InvalidCourseDataException;
import org.example.SistemGestionCourse.domain.model.Course;
import org.example.SistemGestionCourse.domain.repository.CourseRepository;

import java.util.List;

public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course create(Course course) {
        validate(course);
        return courseRepository.save(course);
    }

    @Override
    public Course findById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public Course update(Long id, Course course) {
        findById(id); // valida que exista; lanza CourseNotFoundException si no
        validate(course);
        course.setId(id);
        return courseRepository.update(course);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        courseRepository.deleteById(id);
    }


    private void validate(Course course) {
        if (course.getCode() == null || course.getCode().isBlank()) {
            throw new InvalidCourseDataException("El código del curso no puede estar vacío");
        }
        if (course.getName() == null || course.getName().isBlank()) {
            throw new InvalidCourseDataException("El nombre del curso no puede estar vacío");
        }
        if (course.getMaxCapacity() == null || course.getMaxCapacity() <= 0) {
            throw new InvalidCourseDataException("El cupo máximo debe ser mayor a 0");
        }
    }
}
