package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;

public interface StudentEnrollmentService {

    boolean isEnrolledToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException;

    void enrollToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException;

    void unenrollFromCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException;

    void enrollStudentsToCourses(List<StudentDto> students, List<CourseDto> courses) throws DomainException;

    boolean isEnrolledToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException;

    void enrollToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException;

    void enrollStudentsToGroups(List<StudentDto> students, List<GroupDto> groups) throws DomainException;


}
