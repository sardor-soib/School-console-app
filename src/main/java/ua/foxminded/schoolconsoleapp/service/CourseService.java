package ua.foxminded.schoolconsoleapp.service;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
public interface CourseService {

    @Transactional
    CourseDto create(CourseDto courseDto) throws DAOException;

    Optional<CourseDto> getByID(CourseDto courseDto) throws DAOException;

    Optional<List<CourseDto>> findByName(CourseDto courseDto) throws DAOException;

    @Transactional
    CourseDto update(CourseDto courseDto) throws DAOException;

    @Transactional
    void delete(CourseDto courseDto) throws DAOException;

    Optional<List<CourseDto>> getAll() throws DAOException;
}
