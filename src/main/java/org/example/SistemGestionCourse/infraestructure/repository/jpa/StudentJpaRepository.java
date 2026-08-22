package org.example.SistemGestionCourse.infraestructure.repository.jpa;

import org.example.SistemGestionCourse.infraestructure.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpaRepository extends JpaRepository<StudentEntity, Long> {
}
