package org.example.SistemGestionCourse.aplication.service.impl;

import org.example.SistemGestionCourse.aplication.service.StudentService;
import org.example.SistemGestionCourse.domain.exception.InvalidStudentDataException;
import org.example.SistemGestionCourse.domain.exception.StudentNotFoundException;
import org.example.SistemGestionCourse.domain.model.StudentModel;
import org.example.SistemGestionCourse.domain.repository.StudentRepository;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.regex.Pattern;

public class StudentServiceImpl implements StudentService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");
    private static final int MINIMUM_AGE = 16;

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentModel create(StudentModel student) {
        validate(student);
        return studentRepository.save(student);
    }

    @Override
    public StudentModel findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    public List<StudentModel> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public StudentModel update(Long id, StudentModel student) {
        findById(id); // valida que exista; lanza StudentNotFoundException si no
        validate(student);
        student.setId(id);
        return studentRepository.update(student);
    }

    @Override
    public void delete(Long id) {
        findById(id); // valida que exista antes de borrar
        studentRepository.deleteById(id);
    }


    private void validate(StudentModel student) {
        validateName(student.getFirstName(), "firstName");
        validateName(student.getLastName(), "lastName");
        validateEmail(student.getEmail());
        validateBirthDate(student.getBirthDate());
    }

    private void validateName(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new InvalidStudentDataException("El campo '" + fieldName + "' no puede estar vacío");
        }
    }

    private void validateEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidStudentDataException("El email '" + email + "' no tiene un formato válido");
        }
    }

    private void validateBirthDate(LocalDate birthDate) {
        if (birthDate == null) {
            throw new InvalidStudentDataException("La fecha de nacimiento es obligatoria");
        }
        if (birthDate.isAfter(LocalDate.now())) {
            throw new InvalidStudentDataException("La fecha de nacimiento no puede ser futura");
        }
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        if (age < MINIMUM_AGE) {
            throw new InvalidStudentDataException(
                    "El estudiante debe tener al menos " + MINIMUM_AGE + " años");
        }
    }
}