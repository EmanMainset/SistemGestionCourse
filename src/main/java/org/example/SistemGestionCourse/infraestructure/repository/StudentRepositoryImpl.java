package org.example.SistemGestionCourse.infraestructure.repository;

import org.example.SistemGestionCourse.domain.model.StudentModel;
import org.example.SistemGestionCourse.domain.repository.StudentRepository;
import org.example.SistemGestionCourse.infraestructure.entity.StudentEntity;
import org.example.SistemGestionCourse.infraestructure.mapper.StudentMapper;
import org.example.SistemGestionCourse.infraestructure.repository.jpa.StudentJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final StudentJpaRepository jpaRepository;

    public StudentRepositoryImpl(StudentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public StudentModel save(StudentModel student) {
        StudentEntity saved = jpaRepository.save(StudentMapper.toEntity(student));
        return StudentMapper.toDomain(saved);
    }

    @Override
    public Optional<StudentModel> findById(Long id) {
        return jpaRepository.findById(id).map(StudentMapper::toDomain);
    }

    @Override
    public List<StudentModel> findAll() {
        return jpaRepository.findAll().stream()
                .map(StudentMapper::toDomain)
                .toList();
    }

    @Override
    public StudentModel update(StudentModel student) {
        StudentEntity saved = jpaRepository.save(StudentMapper.toEntity(student));
        return StudentMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
