package org.example.SistemGestionCourse.domain.exception;

public class DuplicateEnrollmentException extends BusinessException {

    public DuplicateEnrollmentException(Long studentId, Long courseId) {
        super("El estudiante %d ya está inscrito activamente en el curso %d"
                .formatted(studentId, courseId));
    }
}
