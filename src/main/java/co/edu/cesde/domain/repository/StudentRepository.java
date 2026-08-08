package co.edu.cesde.domain.repository;

import co.edu.cesde.domain.models.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findById(Long id);
    List<Student> findAll();
    Student update(Student student);
    boolean deleteById(Long id);
    boolean existsById(Long id);
}