package org.example.SistemGestionCourse.domain.exceptions;

public class CourseNotFoundException extends BusinessException {

    public CourseNotFoundException(Long id) {
        super("Course not found: " + id);
    }
}
