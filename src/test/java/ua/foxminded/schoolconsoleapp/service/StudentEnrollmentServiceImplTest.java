package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.mapper.CourseMapper;
import ua.foxminded.schoolconsoleapp.service.impl.StudentEnrollmentServiceImpl;
import ua.foxminded.schoolconsoleapp.service.mapper.GroupMapper;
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
    StudentDao studentDao;
    @MockitoBean
    StudentCourseDao studentCourseDao;
    @MockitoBean
    StudentMapper studentMapper;
    @MockitoBean
    CourseMapper courseMapper;
    @MockitoBean
    GroupMapper groupMapper;

    private StudentEnrollmentServiceImpl service;
    private StudentDto studentDto;
    private CourseDto courseDto;
    private GroupDto groupDto;
    private StudentEntity studentEntity;
    private CourseEntity courseEntity;
    private GroupEntity groupEntity;

    @BeforeEach
    void setUp() {
        service = new StudentEnrollmentServiceImpl(
                studentDao,
                studentCourseDao,
                studentMapper,
                courseMapper,
                groupMapper
        );

        // Initialize test data
        studentDto = StudentDto.builder().id(1).build();
        courseDto = CourseDto.builder().id(1).build();
        groupDto = GroupDto.builder().id(1).build();

        studentEntity = new StudentEntity();
        courseEntity = new CourseEntity();
        groupEntity = new GroupEntity();

        // Setup basic mapping
        when(studentMapper.toEntity(studentDto)).thenReturn(studentEntity);
        when(courseMapper.toEntity(courseDto)).thenReturn(courseEntity);
        when(groupMapper.toEntity(groupDto)).thenReturn(groupEntity);
    }

    @Test
    void enrollToCourse_WhenNotEnrolled_ShouldEnrollSuccessfully() throws DomainException, DAOException {
        // Arrange
        when(studentCourseDao.isAssignedToCourse(studentEntity, courseEntity))
                .thenReturn(false);

        // Act
        service.enrollToCourse(studentDto, courseDto);

        // Assert
        verify(studentCourseDao).assignToCourse(studentEntity, courseEntity);
    }

    @Test
    void enrollToCourse_WhenAlreadyEnrolled_ShouldNotEnrollAgain() throws DomainException, DAOException {
        // Arrange
        when(studentCourseDao.isAssignedToCourse(studentEntity, courseEntity))
                .thenReturn(true);

        // Act
        service.enrollToCourse(studentDto, courseDto);

        // Assert
        verify(studentCourseDao, never()).assignToCourse(any(), any());
    }

    @Test
    void enrollToCourse_WhenDaoFails_ShouldThrowDomainException() throws DAOException {
        // Arrange
        when(studentCourseDao.isAssignedToCourse(any(), any()))
                .thenThrow(new DAOException("Database error"));

        // Act & Assert
        assertThrows(DomainException.class, () ->
                service.enrollToCourse(studentDto, courseDto));
    }

    @Test
    void unenrollFromCourse_WhenEnrolled_ShouldUnenrollSuccessfully() throws DomainException, DAOException {
        // Arrange
        when(studentCourseDao.isAssignedToCourse(studentEntity, courseEntity))
                .thenReturn(true);

        // Act
        service.unenrollFromCourse(studentDto, courseDto);

        // Assert
        verify(studentCourseDao).removeFromCourse(studentEntity, courseEntity);
    }

    @Test
    void unenrollFromCourse_WhenNotEnrolled_ShouldDoNothing() throws DomainException, DAOException {
        // Arrange
        when(studentCourseDao.isAssignedToCourse(studentEntity, courseEntity))
                .thenReturn(false);

        // Act
        service.unenrollFromCourse(studentDto, courseDto);

        // Assert
        verify(studentCourseDao, never()).removeFromCourse(any(), any());
    }

    @Test
    void enrollToGroup_WhenNotEnrolled_ShouldEnrollSuccessfully() throws DomainException, DAOException {
        // Arrange
        when(studentDao.isAssignedToGroup(studentEntity, groupEntity))
                .thenReturn(false);

        // Act
        service.enrollToGroup(studentDto, groupDto);

        // Assert
        verify(studentDao).assignToGroup(studentEntity, groupEntity);
    }

    @Test
    void enrollStudentsToCourses_WithValidData_ShouldEnrollSuccessfully() throws DomainException, DAOException {
        // Arrange
        List<StudentDto> students = Collections.singletonList(studentDto);
        List<CourseDto> courses = Collections.singletonList(courseDto);
        when(studentCourseDao.isAssignedToCourse(any(), any())).thenReturn(false);

        // Act
        service.enrollStudentsToCourses(students, courses);

        // Assert
        verify(studentCourseDao, atLeastOnce()).assignToCourse(any(), any());
    }

    @Test
    void enrollStudentsToCourses_WithNullStudents_ShouldThrowDomainException() {
        // Act & Assert
        assertThrows(DomainException.class, () ->
                service.enrollStudentsToCourses(null, Collections.singletonList(courseDto)));
    }

    @Test
    void enrollStudentsToGroups_WithValidData_ShouldEnrollSuccessfully() throws DomainException, DAOException {
        // Arrange
        List<StudentDto> students = new ArrayList<>();
        // Add enough students to meet the minimum requirement (>10)
        for (int i = 0; i < 11; i++) {
            students.add(StudentDto.builder().id(i).build());
            when(studentMapper.toEntity(any(StudentDto.class))).thenReturn(new StudentEntity());
        }
        List<GroupDto> groups = Collections.singletonList(groupDto);
        when(studentDao.isAssignedToGroup(any(), any())).thenReturn(false);

        // Act
        service.enrollStudentsToGroups(students, groups);

        // Assert
        verify(studentDao, atLeastOnce()).assignToGroup(any(), any());
    }


    @Test
    void isEnrolledToCourse_ShouldReturnCorrectStatus() throws DomainException, DAOException {
        // Arrange
        when(studentCourseDao.isAssignedToCourse(studentEntity, courseEntity))
                .thenReturn(true);

        // Act
        boolean result = service.isEnrolledToCourse(studentDto, courseDto);

        // Assert
        assertTrue(result);
    }

    @Test
    void isEnrolledToGroup_ShouldReturnCorrectStatus() throws DomainException, DAOException {
        // Arrange
        when(studentDao.isAssignedToGroup(studentEntity, groupEntity))
                .thenReturn(true);

        // Act
        boolean result = service.isEnrolledToGroup(studentDto, groupDto);

        // Assert
        assertTrue(result);
    }
}