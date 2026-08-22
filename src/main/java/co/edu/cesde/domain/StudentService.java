package co.edu.cesde.domain;

import co.edu.cesde.aplication.service.StudentNotFoundException;
import co.edu.cesde.domain.models.Student;
import co.edu.cesde.domain.repository.StudentRepository;
;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentService() {

        studentRepository = null;
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student update(Student student) throws StudentNotFoundException {

        if (student.getId() == null || !studentRepository.existsById(student.getId())) {
            throw new StudentNotFoundException(student.getId());
        }

        return studentRepository.update(student);
    }

    public boolean deleteById(Long id) throws StudentNotFoundException {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }

        return studentRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }

    public Student findStudentOrThrow(Long id) throws StudentNotFoundException {
        return this.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student create(Student student) {
        return this.save(student);
    }
}
