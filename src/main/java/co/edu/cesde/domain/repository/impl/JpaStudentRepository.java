package co.edu.cesde.domain.repository.impl;

import co.edu.cesde.domain.models.Student;
import co.edu.cesde.domain.repository.StudentRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository

public class JpaStudentRepository implements StudentRepository {
    private final StudentRepository studentRepository;

    public JpaStudentRepository(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student save(Student student) {
        return null;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Student> finByStudentId(long studentId) {
        return Optional.empty();
    }

    @Override
    public List<Student> findAll() {
        return null;
    }

    @Override
    public Student update(Student student) {
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return false;
    }

    @Override
    public boolean existsById(Long id) {
        return false;
    }
}
