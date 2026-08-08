package org.example.SistemGestionCourse.domain.exceptions;

public class StudentNotFoundException extends BusinessException {

    public StudentNotFoundException(Long id) {
        super("Student not found: " + id);
    }
}
