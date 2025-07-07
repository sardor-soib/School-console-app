package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.Course;
import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    Course create(CourseDto courseDto) throws DAOException;

    Optional<Course> getByID(CourseDto courseDto) throws DAOException;

    Course update(CourseDto courseDto) throws DAOException;

    void delete(CourseDto courseDto) throws DAOException;

    Optional<Course> findByName(CourseDto courseDto) throws DAOException;

    Optional<List<Course>> getAll() throws DAOException;
}
