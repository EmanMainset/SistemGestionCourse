package org.example.SistemGestionCourse.infraestructure.mapper;

import org.example.SistemGestionCourse.domain.model.StudentModel;
import org.example.SistemGestionCourse.infraestructure.entity.StudentEntity;

/**
 * Traduce entre StudentModel (domain) y StudentEntity (persistencia).
 * Es el único lugar del sistema que conoce ambos tipos a la vez.
 */
public class StudentMapper {

    private StudentMapper() {
    }

    public static StudentEntity toEntity(StudentModel model) {
        if (model == null) {
            return null;
        }
        return new StudentEntity(
                model.getId(),
                model.getFirstName(),
                model.getLastName(),
                model.getEmail(),
                model.getBirthDate()
        );
    }

    public static StudentModel toDomain(StudentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new StudentModel(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getBirthDate()
        );
    }
}
