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
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.impl.StudentEnrollmentServiceImpl;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@SpringBootTest(classes = {StudentEnrollmentServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class StudentEnrollmentServiceImplTest {

    @MockitoBean
    private StudentRepository studentRepository;

    @MockitoBean
    private CourseRepository courseRepository;

    @Autowired
    private StudentEnrollmentServiceImpl service;

    private StudentDto studentDto;
    private CourseDto courseDto;
    private GroupDto groupDto;
    private StudentEntity studentEntity;
    private CourseEntity courseEntity;

    @BeforeEach
    void setUp() {
        studentDto = StudentDto.builder().id(1L).build();
        courseDto = CourseDto.builder().id(1L).build();
        groupDto = GroupDto.builder().id(1L).build();

        studentEntity = new StudentEntity();
        studentEntity.setId(1L);
        studentEntity.setCourses(new HashSet<>());

        courseEntity = new CourseEntity();
        courseEntity.setId(1L);
    }

    @Test
    void isEnrolledToCourse_ShouldReturnTrue_WhenEnrolled() throws DomainException {
        studentEntity.getCourses().add(courseEntity);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));

        boolean result = service.isEnrolledToCourse(studentDto, courseDto);

        assertTrue(result);
        verify(studentRepository).findById(1L);
    }

    @Test
    void isEnrolledToCourse_ShouldReturnFalse_WhenStudentNotFound() throws DomainException {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        boolean result = service.isEnrolledToCourse(studentDto, courseDto);

        assertFalse(result);
        verify(studentRepository).findById(1L);
    }

    @Test
    void isEnrolledToCourse_ShouldReturnFalse_WhenNotEnrolled() throws DomainException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));

        boolean result = service.isEnrolledToCourse(studentDto, courseDto);

        assertFalse(result);
        verify(studentRepository).findById(1L);
    }

    @Test
    void enrollToCourse_WhenNotEnrolled_ShouldEnrollSuccessfully() throws DomainException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(courseEntity));
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(studentEntity);

        service.enrollToCourse(studentDto, courseDto);

        verify(studentRepository).save(any(StudentEntity.class));
        assertTrue(studentEntity.getCourses().contains(courseEntity));
    }

    @Test
    void enrollToCourse_WhenAlreadyEnrolled_ShouldNotEnrollAgain() throws DomainException {
        studentEntity.getCourses().add(courseEntity);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(courseEntity));

        service.enrollToCourse(studentDto, courseDto);

        verify(studentRepository, never()).save(any(StudentEntity.class));
    }

    @Test
    void unenrollFromCourse_WhenEnrolled_ShouldUnenrollSuccessfully() throws DomainException {
        studentEntity.getCourses().add(courseEntity);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(courseEntity));
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(studentEntity);

        service.unenrollFromCourse(studentDto, courseDto);

        verify(studentRepository).save(any(StudentEntity.class));
        assertFalse(studentEntity.getCourses().contains(courseEntity));
    }

    @Test
    void enrollStudentsToCourses_WithNullStudents_ShouldThrowException() {
        assertThrows(DomainException.class, () -> service.enrollStudentsToCourses(null, List.of(courseDto)));
    }

    @Test
    void enrollStudentsToCourses_WithValidData_ShouldEnrollSuccessfully() throws DomainException {
        List<StudentDto> students = Collections.singletonList(studentDto);
        List<CourseDto> courses = Collections.singletonList(courseDto);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(courseEntity));
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(studentEntity);

        service.enrollStudentsToCourses(students, courses);

        verify(studentRepository, atLeastOnce()).save(any(StudentEntity.class));
    }

    @Test
    void isEnrolledToGroup_ShouldReturnTrue_WhenEnrolled() throws DomainException {
        studentEntity.setGroupId(groupDto.id());
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));

        boolean result = service.isEnrolledToGroup(studentDto, groupDto);

        assertTrue(result);
        verify(studentRepository).findById(1L);
    }

    @Test
    void isEnrolledToGroup_ShouldReturnFalse_WhenNotEnrolled() throws DomainException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));

        boolean result = service.isEnrolledToGroup(studentDto, groupDto);

        assertFalse(result);
        verify(studentRepository).findById(1L);
    }

    @Test
    void enrollToGroup_WhenNotEnrolled_ShouldEnrollSuccessfully() throws DomainException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(studentEntity);

        service.enrollToGroup(studentDto, groupDto);

        verify(studentRepository).save(any(StudentEntity.class));
        assertEquals(groupDto.id(), studentEntity.getGroupId());
    }

    @Test
    void enrollStudentsToGroups_WithValidData_ShouldEnrollSuccessfully() throws DomainException {
        List<StudentDto> students = new ArrayList<>();
        for (long i = 0L; i < 11; i++) {
            students.add(StudentDto.builder().id(i).build());
            StudentEntity student = new StudentEntity();
            student.setId(i);
            when(studentRepository.findById(i)).thenReturn(Optional.of(student));
            when(studentRepository.save(any(StudentEntity.class))).thenReturn(student);
        }

        List<GroupDto> groups = Collections.singletonList(groupDto);

        service.enrollStudentsToGroups(students, groups);

        verify(studentRepository, atLeast(11)).save(any(StudentEntity.class));
    }
}