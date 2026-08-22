package co.edu.cesde.domain.models;

import co.edu.cesde.domain.models.Course;
import co.edu.cesde.domain.models.EnrollmentStatus;
import co.edu.cesde.domain.models.Student;

public class Enrollment {
    private Long id;
    private Student student;
    private Course course;
    private EnrollmentStatus status; // Usamos el enum aquí

    public Enrollment() {
    }

    public Enrollment(Long id, Student student, Course course, EnrollmentStatus status) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.status = status;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
}
