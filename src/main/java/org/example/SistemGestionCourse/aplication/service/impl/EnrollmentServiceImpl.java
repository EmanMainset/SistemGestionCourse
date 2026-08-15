package org.example.SistemGestionCourse.aplication.service.impl;

import org.example.SistemGestionCourse.aplication.service.EnrollmentService;
import org.example.SistemGestionCourse.domain.exception.CourseCapacityExceededException;
import org.example.SistemGestionCourse.domain.exception.CourseNotFoundException;
import org.example.SistemGestionCourse.domain.exception.DuplicateEnrollmentException;
import org.example.SistemGestionCourse.domain.exception.EnrollmentNotFoundException;
import org.example.SistemGestionCourse.domain.exception.StudentNotFoundException;
import org.example.SistemGestionCourse.domain.model.Course;
import org.example.SistemGestionCourse.domain.model.Enrollment;
import org.example.SistemGestionCourse.domain.model.EnrollmentStatus;
import org.example.SistemGestionCourse.domain.repository.CourseRepository;
import org.example.SistemGestionCourse.domain.repository.EnrollmentRepository;
import org.example.SistemGestionCourse.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Implementación de {@link EnrollmentService}.
 * <p>
 * A diferencia de {@code StudentServiceImpl} y {@code CourseServiceImpl},
 * depende de TRES repositorios: necesita {@code StudentRepository} y
 * {@code CourseRepository} para verificar que ambos existan antes de
 * inscribir, además de su propio {@code EnrollmentRepository}. Esto es
 * normal en un Service que orquesta una relación entre dos entidades.
 */
@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository,
                                 StudentRepository studentRepository,
                                 CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public Enrollment create(Long studentId, Long courseId) {
        studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException(courseId));

        validateNotAlreadyEnrolled(studentId, courseId);
        validateCapacity(course);

        Enrollment enrollment = new Enrollment(null, studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment findById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
    }

    @Override
    public List<Enrollment> findAll() {
        return enrollmentRepository.findAll();
    }

    @Override
    public Enrollment cancel(Long id) {
        Enrollment enrollment = findById(id);
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        return enrollmentRepository.update(enrollment);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        enrollmentRepository.deleteById(id);
    }

    // ---------- Validaciones de negocio ----------

    private void validateNotAlreadyEnrolled(Long studentId, Long courseId) {
        boolean alreadyEnrolled = enrollmentRepository.findByStudentId(studentId).stream()
                .anyMatch(e -> e.getCourseId().equals(courseId) && e.getStatus() == EnrollmentStatus.ACTIVE);
        if (alreadyEnrolled) {
            throw new DuplicateEnrollmentException(studentId, courseId);
        }
    }

    private void validateCapacity(Course course) {
        long activeCount = enrollmentRepository.findByCourseId(course.getId()).stream()
                .filter(e -> e.getStatus() == EnrollmentStatus.ACTIVE)
                .count();
        if (activeCount >= course.getMaxCapacity()) {
            throw new CourseCapacityExceededException(course.getId());
        }
    }
}
