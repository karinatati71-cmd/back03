package co.edu.cesde.domain.repository;

import co.edu.cesde.domain.models.Course;
import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    Course save(Course course);
    Optional<Course> findById(Long id);
    List<Course> findAll();
    Course update(Course course);
    boolean deleteById(Long id);
    boolean existsById(Long id);
}