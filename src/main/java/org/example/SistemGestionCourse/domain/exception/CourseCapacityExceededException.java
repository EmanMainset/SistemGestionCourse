package org.example.SistemGestionCourse.domain.exception;

public class CourseCapacityExceededException extends BusinessException {

    public CourseCapacityExceededException(Long courseId) {
        super("El curso %d alcanzó su cupo máximo".formatted(courseId));
    }
}