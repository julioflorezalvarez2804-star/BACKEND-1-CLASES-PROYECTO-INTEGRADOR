package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.model.Student;

import java.util.List;

public interface StudentService {

    Student create(Student student);

    boolean update(Student updatedStudent);

    boolean delete(Long studentId);

    Student findBy

    int count();
}
