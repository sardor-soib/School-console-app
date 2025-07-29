package ua.foxminded.schoolconsoleapp.ui.console;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.CourseService;
import ua.foxminded.schoolconsoleapp.service.GroupService;
import ua.foxminded.schoolconsoleapp.service.StudentEnrollmentService;
import ua.foxminded.schoolconsoleapp.service.StudentService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SchoolManagerImplTest {

    @Mock
    private StudentService studentService;
    @Mock
    private GroupService groupService;
    @Mock
    private CourseService courseService;
    @Mock
    private StudentEnrollmentService studentEnrollmentService;
    @Mock
    private Scanner scanner;

    private SchoolManagerImpl schoolManager;

    @BeforeEach
    void setUp() {
        UserInput userInput = new UserInput(scanner);
        schoolManager = new SchoolManagerImpl(studentService, groupService, courseService, studentEnrollmentService);
        schoolManager.userInput = userInput;
    }

    @Test
    void initializeData_ShouldInitializeAllLists() throws DomainException, DAOException {
        when(groupService.getAll()).thenReturn(Optional.of(new ArrayList<>()));
        when(studentService.getAll()).thenReturn(Optional.of(new ArrayList<>()));
        when(courseService.getAll()).thenReturn(Optional.of(new ArrayList<>()));

        schoolManager.initializeData();

        verify(groupService).getAll();
        verify(studentService).getAll();
        verify(courseService).getAll();
    }

    @Test
    void processChoice_ShouldHandleFindGroupsByStudentCount() throws DomainException {
        when(scanner.hasNextInt()).thenReturn(true);
        when(scanner.nextInt()).thenReturn(10);
        when(groupService.findGroupsByStudentCount(10))
                .thenReturn(Optional.of(new ArrayList<>()));

        schoolManager.processChoice(1);

        verify(groupService).findGroupsByStudentCount(10);
    }

    @Test
    void processChoice_ShouldHandleFindStudentsByCourse() throws DomainException, DAOException {
        when(scanner.nextLine()).thenReturn("Math");
        when(studentService.findByCourseName(argThat(course -> "Math".equals(course.getName()))))
                .thenReturn(Optional.of(new ArrayList<>()));

        schoolManager.processChoice(2);

        verify(studentService).findByCourseName(any(CourseDto.class));
    }

    @Test
    void processChoice_ShouldHandleCreateStudent() throws DomainException, DAOException {
        when(scanner.nextLine()).thenReturn("John Doe");
        StudentDto expectedStudent = StudentDto.builder().id(1L).firstName("John").lastName("Doe").build();
        when(studentService.create(argThat(student ->
                "John".equals(student.firstName()) && "Doe".equals(student.lastName()))))
                .thenReturn(expectedStudent);

        schoolManager.processChoice(3);

        verify(studentService).create(any(StudentDto.class));
    }

    @Test
    void processChoice_ShouldHandleDeleteStudent() throws DomainException, DAOException {
        when(scanner.hasNextLong()).thenReturn(true);
        when(scanner.nextLong()).thenReturn(1L);

        schoolManager.processChoice(4);

        verify(studentService).delete(argThat(student -> student.id() == 1L));
    }

    @Test
    void processChoice_ShouldHandleEnrollToCourse() throws DomainException {
        when(scanner.hasNextLong()).thenReturn(true, true);
        when(scanner.nextLong()).thenReturn(1L, 2L);

        schoolManager.processChoice(5);

        verify(studentEnrollmentService).enrollToCourse(
                argThat(student -> student.id() == 1L),
                argThat(course -> course.getId() == 2L)
        );
    }

    @Test
    void processChoice_ShouldHandleUnenrollFromCourse() throws DomainException {
        when(scanner.hasNextLong()).thenReturn(true, true);
        when(scanner.nextLong()).thenReturn(1L, 2L);

        schoolManager.processChoice(6);

        verify(studentEnrollmentService).unenrollFromCourse(
                argThat(student -> student.id() == 1L),
                argThat(course -> course.getId() == 2L)
        );
    }

    @Test
    void processChoice_ShouldHandleInvalidChoice() throws DomainException {
        schoolManager.processChoice(7);

        verifyNoInteractions(studentService, groupService, courseService, studentEnrollmentService);
    }

    @Test
    void run_ShouldExitOnZeroChoice() throws DomainException, DAOException {
        when(scanner.hasNextInt()).thenReturn(true);
        when(scanner.nextInt()).thenReturn(0);
        when(groupService.getAll()).thenReturn(Optional.of(new ArrayList<>()));
        when(studentService.getAll()).thenReturn(Optional.of(new ArrayList<>()));
        when(courseService.getAll()).thenReturn(Optional.of(new ArrayList<>()));

        schoolManager.run();

        verify(studentEnrollmentService).enrollStudentsToCourses(any(), any());
        verify(studentEnrollmentService).enrollStudentsToGroups(any(), any());
    }
}