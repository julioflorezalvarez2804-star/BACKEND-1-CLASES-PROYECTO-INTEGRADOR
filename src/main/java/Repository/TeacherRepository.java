package co.edu.cesde.ga.app.repository;

import co.edu.cesde.ga.app.models.Teacher;

import java.util.List;

public class TeacherRepositoryInMemory implements Teacher;

public interface TeacherRepository {

    Teacher create(Teacher teacher);

    boolean delete(long teacherId);

    boolean update(Teacher teacherUpdate);

    Teacher findById(long teacherId);

    List<Teacher> findAll();

    boolean existsByDocumentNumber(String documentNumber);

    Teacher findByDocumentNumber(String documentNumber);
}