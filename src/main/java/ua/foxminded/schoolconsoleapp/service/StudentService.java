package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    StudentDto create(StudentDto studentDto) throws DAOException;

    Optional<StudentDto> getByID(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> findByName(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> findByCourseName(CourseDto courseDto) throws DAOException;

    StudentDto update(StudentDto studentDto) throws DAOException;

    void delete(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> getAll() throws DAOException;
}
