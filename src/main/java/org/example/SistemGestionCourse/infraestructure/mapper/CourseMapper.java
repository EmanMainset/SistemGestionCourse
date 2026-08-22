package org.example.SistemGestionCourse.infraestructure.mapper;

import org.example.SistemGestionCourse.domain.model.Course;
import org.example.SistemGestionCourse.infraestructure.entity.CourseEntity;

public class CourseMapper {

    private CourseMapper() {
    }

    public static CourseEntity toEntity(Course model) {
        if (model == null) {
            return null;
        }
        return new CourseEntity(
                model.getId(),
                model.getCode(),
                model.getName(),
                model.getDescription(),
                model.getMaxCapacity()
        );
    }

    public static Course toDomain(CourseEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Course(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getDescription(),
                entity.getMaxCapacity()
        );
    }
}
