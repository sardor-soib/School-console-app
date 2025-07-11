package ua.foxminded.schoolconsoleapp.service;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
public interface StudentService {

    @Transactional
    StudentDto create(StudentDto studentDto) throws DAOException;

    Optional<StudentDto> getByID(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> findByName(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> findByCourseName(CourseDto courseDto) throws DAOException;

    @Transactional
    StudentDto update(StudentDto studentDto) throws DAOException;

    @Transactional
    void delete(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> getAll() throws DAOException;
}
