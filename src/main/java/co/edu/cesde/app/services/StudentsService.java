package co.edu.cesde.app.services;

import co.edu.cesde.domain.models.Student;
import co.edu.cesde.domain.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

public class StudentsService {

    private final StudentRepository studentRepository;


    public StudentsService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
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

    public Student update(Student student) {
        if (studentRepository.existsById(student.getId())) {
            return studentRepository.update(student);
        }
        return null;
    }

    public boolean deleteById(Long id) {
        if (studentRepository.existsById(id)) {
            return studentRepository.deleteById(id);
        }
        return false;
    }

    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }
}
