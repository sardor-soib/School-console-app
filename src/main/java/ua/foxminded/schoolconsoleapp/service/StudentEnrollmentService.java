package ua.foxminded.schoolconsoleapp.service;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;

@Transactional(readOnly = true)
public interface StudentEnrollmentService {

    boolean isEnrolledToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException;

    @Transactional
    void enrollToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException;

    @Transactional
    void unenrollFromCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException;

    @Transactional
    void enrollStudentsToCourses(List<StudentDto> students, List<CourseDto> courses) throws DomainException;

    boolean isEnrolledToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException;

    @Transactional
    void enrollToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException;

    @Transactional
    void enrollStudentsToGroups(List<StudentDto> students, List<GroupDto> groups) throws DomainException;


}
