package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.service.Course;

import java.util.List;
import java.util.Optional;

public interface CourseDao {
    Course create(String name, String description) throws DAOException;

    Optional<Course> getByID(int id) throws DAOException;

    Course update(int id, String name, String description) throws DAOException;

    void delete(int id) throws DAOException;

    Optional<Course> findByName(String name) throws DAOException;

    Optional<List<Course>> getAll() throws DAOException;

}
