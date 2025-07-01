package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.service.Student;

import java.util.List;
import java.util.Optional;

public interface StudentDao {
    Student create(String firstName, String lastName) throws DAOException;

    Optional<Student> getByID(int id) throws DAOException;

    Optional<List<Student>> findByName(String firstName, String lastName) throws DAOException;

    Optional<List<Student>> findByCourseName(String courseName) throws DAOException;

    Student update(int id, String firstName, String lastName) throws DAOException;

    void assignToGroup(int studentId, int groupId) throws DAOException;

    void delete(int id) throws DAOException;

    Optional<List<Student>> getAll() throws DAOException;


}
