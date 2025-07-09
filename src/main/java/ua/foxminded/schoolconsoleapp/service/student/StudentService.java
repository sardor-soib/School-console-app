package ua.foxminded.schoolconsoleapp.service.student;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.StudentDto;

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
