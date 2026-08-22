package co.edu.cesde.domain.repository;
import co.edu.cesde.domain.models.Student;
import co.edu.cesde.aplication.StudentsService;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    Student save(Student student);
    Optional<Student> findById(Long id);

    Optional<Student> finByStudentId(long studentId);

    List<Student> findAll();
    Student update(Student student);
    boolean deleteById(Long id);
    boolean existsById(Long id);
}