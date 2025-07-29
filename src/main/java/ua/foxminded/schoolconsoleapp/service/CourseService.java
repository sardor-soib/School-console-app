package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    CourseDto save(CourseDto courseDto) throws DAOException;

    Optional<CourseDto> getByID(CourseDto courseDto) throws DAOException;

    Optional<List<CourseDto>> findByName(CourseDto courseDto) throws DAOException;

    void delete(CourseDto courseDto) throws DAOException;

    Optional<List<CourseDto>> getAll() throws DAOException;
}
