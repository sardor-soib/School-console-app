package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.Student;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.StudentDto;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    StudentDto create(StudentDto studentDto) throws DAOException;

    Optional<StudentDto> getByID(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> findByName(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> findByCourseName(CourseDto courseDto) throws DAOException;

    StudentDto update(StudentDto studentDto) throws DAOException;

    void assignToGroup(StudentDto studentDto, GroupDto groupDto) throws DAOException;

    void delete(StudentDto studentDto) throws DAOException;

    Optional<List<StudentDto>> getAll() throws DAOException;

    boolean isAssignedToCourse(StudentDto studentDto, CourseDto courseDto) throws DAOException;

    void assignToCourse(StudentDto studentDto, CourseDto courseDto) throws DAOException;

    void unassignFromCourse(StudentDto studentDto, CourseDto courseDto) throws DAOException;

}
