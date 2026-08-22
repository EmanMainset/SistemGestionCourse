package org.example.SistemGestionCourse.infraestructure.mapper;

import org.example.SistemGestionCourse.domain.model.Enrollment;
import org.example.SistemGestionCourse.infraestructure.entity.EnrollmentEntity;

public class EnrollmentMapper {

    private EnrollmentMapper() {
    }

    public static EnrollmentEntity toEntity(Enrollment model) {
        if (model == null) {
            return null;
        }
        return new EnrollmentEntity(
                model.getId(),
                model.getStudentId(),
                model.getCourseId(),
                model.getEnrollmentDate(),
                model.getStatus()
        );
    }

    public static Enrollment toDomain(EnrollmentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Enrollment(
                entity.getId(),
                entity.getStudentId(),
                entity.getCourseId(),
                entity.getEnrollmentDate(),
                entity.getStatus()
        );
    }
}
