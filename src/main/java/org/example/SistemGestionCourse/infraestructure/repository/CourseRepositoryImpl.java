package org.example.SistemGestionCourse.infraestructure.repository;

import org.example.SistemGestionCourse.domain.model.Course;
import org.example.SistemGestionCourse.domain.repository.CourseRepository;
import org.example.SistemGestionCourse.infraestructure.entity.CourseEntity;
import org.example.SistemGestionCourse.infraestructure.mapper.CourseMapper;
import org.example.SistemGestionCourse.infraestructure.repository.jpa.CourseJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryImpl implements CourseRepository {

    private final CourseJpaRepository jpaRepository;

    public CourseRepositoryImpl(CourseJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Course save(Course course) {
        CourseEntity saved = jpaRepository.save(CourseMapper.toEntity(course));
        return CourseMapper.toDomain(saved);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return jpaRepository.findById(id).map(CourseMapper::toDomain);
    }

    @Override
    public List<Course> findAll() {
        return jpaRepository.findAll().stream()
                .map(CourseMapper::toDomain)
                .toList();
    }

    @Override
    public Course update(Course course) {
        CourseEntity saved = jpaRepository.save(CourseMapper.toEntity(course));
        return CourseMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
