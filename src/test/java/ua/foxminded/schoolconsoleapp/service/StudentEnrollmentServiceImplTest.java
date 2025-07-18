package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.CourseRepository;
import ua.foxminded.schoolconsoleapp.dao.StudentRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.impl.StudentEnrollmentServiceImpl;
import ua.foxminded.schoolconsoleapp.service.mapper.StudentMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@SpringBootTest(classes = {StudentEnrollmentServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class StudentEnrollmentServiceImplTest {

    @MockitoBean
    StudentRepository studentRepository;
    @MockitoBean
    StudentMapper studentMapper;

    private StudentEnrollmentServiceImpl service;
    private StudentDto studentDto;
    private CourseDto courseDto;
    private GroupDto groupDto;

    @Autowired
    private CourseRepository courseRepository;

    @BeforeEach
    void setUp() {
        service = new StudentEnrollmentServiceImpl(studentRepository, courseRepository);

        // Initialize test data
        studentDto = StudentDto.builder().id(1).build();
        courseDto = CourseDto.builder().id(1).build();
        groupDto = GroupDto.builder().id(1).build();
    }

    @Test
    void enrollToCourse_WhenNotEnrolled_ShouldEnrollSuccessfully() throws DomainException {
        // Arrange
        when(service.isEnrolledToCourse(studentDto, courseDto))
                .thenReturn(false);

        // Act
        service.enrollToCourse(studentDto, courseDto);

        // Assert
        verify(service).enrollToCourse(studentDto, courseDto);
    }

    @Test
    void enrollToCourse_WhenAlreadyEnrolled_ShouldNotEnrollAgain() throws DomainException {
        // Arrange
        when(service.isEnrolledToCourse(studentDto, courseDto))
                .thenReturn(true);

        // Act
        service.enrollToCourse(studentDto, courseDto);

        // Assert
        verify(service, never()).enrollToCourse(any(), any());
    }

    @Test
    void enrollToCourse_WhenDaoFails_ShouldThrowDomainException() throws DomainException {
        // Arrange
        when(service.isEnrolledToCourse(any(), any())).thenThrow(new DAOException("Database error"));

        // Act & Assert
        assertThrows(DomainException.class, () ->
                service.enrollToCourse(studentDto, courseDto));
    }

    @Test
    void unenrollFromCourse_WhenEnrolled_ShouldUnenrollSuccessfully() throws DomainException {
        // Arrange
        when(service.isEnrolledToCourse(studentDto, courseDto))
                .thenReturn(true);

        // Act
        service.unenrollFromCourse(studentDto, courseDto);

        // Assert
        verify(service).unenrollFromCourse(studentDto, courseDto);
    }

    @Test
    void unenrollFromCourse_WhenNotEnrolled_ShouldDoNothing() throws DomainException {
        // Arrange
        when(service.isEnrolledToCourse(studentDto, courseDto))
                .thenReturn(false);

        // Act
        service.unenrollFromCourse(studentDto, courseDto);

        // Assert
        verify(service, never()).unenrollFromCourse(any(), any());
    }

    @Test
    void enrollToGroup_WhenNotEnrolled_ShouldEnrollSuccessfully() throws DomainException {
        // Arrange
        when(service.isEnrolledToGroup(studentDto, groupDto)).thenReturn(false);

        // Act
        service.enrollToGroup(studentDto, groupDto);

        // Assert
        verify(service).enrollToGroup(studentDto, groupDto);
    }

    @Test
    void enrollStudentsToCourses_WithValidData_ShouldEnrollSuccessfully() throws DomainException {
        // Arrange
        List<StudentDto> students = Collections.singletonList(studentDto);
        List<CourseDto> courses = Collections.singletonList(courseDto);
        when(service.isEnrolledToCourse(any(), any())).thenReturn(false);

        // Act
        service.enrollStudentsToCourses(students, courses);

        // Assert
        verify(service, atLeastOnce()).enrollToCourse(any(), any());
    }

    @Test
    void enrollStudentsToCourses_WithNullStudents_ShouldThrowDomainException() {
        // Act & Assert
        assertThrows(DomainException.class, () ->
                service.enrollStudentsToCourses(null, Collections.singletonList(courseDto)));
    }

    @Test
    void enrollStudentsToGroups_WithValidData_ShouldEnrollSuccessfully() throws DomainException {
        // Arrange
        List<StudentDto> students = new ArrayList<>();
        // Add enough students to meet the minimum requirement (>10)
        for (int i = 0; i < 11; i++) {
            students.add(StudentDto.builder().id(i).build());
            when(studentMapper.toEntity(any(StudentDto.class))).thenReturn(new StudentEntity());
        }
        List<GroupDto> groups = Collections.singletonList(groupDto);
        when(service.isEnrolledToGroup(any(), any())).thenReturn(false);

        // Act
        service.enrollStudentsToGroups(students, groups);

        // Assert
        verify(service, atLeastOnce()).enrollToGroup(any(), any());
    }


    @Test
    void isEnrolledToCourse_ShouldReturnCorrectStatus() throws DomainException {
        // Arrange
        when(service.isEnrolledToCourse(studentDto, courseDto))
                .thenReturn(true);

        // Act
        boolean result = service.isEnrolledToCourse(studentDto, courseDto);

        // Assert
        assertTrue(result);
    }

    @Test
    void isEnrolledToGroup_ShouldReturnCorrectStatus() throws DomainException {
        // Arrange
        when(service.isEnrolledToGroup(studentDto, groupDto)).thenReturn(true);

        // Act
        boolean result = service.isEnrolledToGroup(studentDto, groupDto);

        // Assert
        assertTrue(result);
    }
}