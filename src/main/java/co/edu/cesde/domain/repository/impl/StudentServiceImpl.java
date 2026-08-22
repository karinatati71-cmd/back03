package co.edu.cesde.domain.repository.impl;



import co.edu.cesde.domain.StudentService;
import co.edu.cesde.domain.repository.StudentRepository;

public abstract class StudentServiceImpl extends StudentService {
    private final StudentRepository studentRepository;


    protected StudentServiceImpl() {
        super();
        studentRepository = null;
    }
}
