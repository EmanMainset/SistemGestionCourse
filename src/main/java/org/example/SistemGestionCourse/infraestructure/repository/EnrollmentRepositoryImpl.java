package org.example.SistemGestionCourse.infraestructure.repository;

import org.example.SistemGestionCourse.domain.model.Enrollment;
import org.example.SistemGestionCourse.domain.repository.EnrollmentRepository;
import org.example.SistemGestionCourse.infraestructure.entity.EnrollmentEntity;
import org.example.SistemGestionCourse.infraestructure.mapper.EnrollmentMapper;
import org.example.SistemGestionCourse.infraestructure.repository.jpa.EnrollmentJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    private final EnrollmentJpaRepository jpaRepository;

    public EnrollmentRepositoryImpl(EnrollmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        EnrollmentEntity saved = jpaRepository.save(EnrollmentMapper.toEntity(enrollment));
        return EnrollmentMapper.toDomain(saved);
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return jpaRepository.findById(id).map(EnrollmentMapper::toDomain);
    }

    @Override
    public List<Enrollment> findAll() {
        return jpaRepository.findAll().stream()
                .map(EnrollmentMapper::toDomain)
                .toList();
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        return jpaRepository.findByStudentId(studentId).stream()
                .map(EnrollmentMapper::toDomain)
                .toList();
    }

    @Override
    public List<Enrollment> findByCourseId(Long courseId) {
        return jpaRepository.findByCourseId(courseId).stream()
                .map(EnrollmentMapper::toDomain)
                .toList();
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        EnrollmentEntity saved = jpaRepository.save(EnrollmentMapper.toEntity(enrollment));
        return EnrollmentMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
