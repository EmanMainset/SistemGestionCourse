package org.example.SistemGestionCourse.infraestructure.repository.jpa;

import org.example.SistemGestionCourse.infraestructure.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentEntity, Long> {

    List<EnrollmentEntity> findByStudentId(Long studentId);

    List<EnrollmentEntity> findByCourseId(Long courseId);
}
