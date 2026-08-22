package org.example.SistemGestionCourse.infraestructure.repository.jpa;

import org.example.SistemGestionCourse.infraestructure.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseJpaRepository extends JpaRepository<CourseEntity, Long> {
}
