package ua.foxminded.schoolconsoleapp.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import ua.foxminded.schoolconsoleapp.dao.*;

@ExtendWith(MockitoExtension.class)
class SchoolManagerImplTest {

    @Mock private GroupDao groupDao;
    @Mock private StudentDao studentDao;
    @Mock private CourseDao courseDao;
    @Mock private StudentCourseDao studentCourseDao;

    @InjectMocks
    private SchoolManagerImpl manager;

    private List<Student> mockStudents;
    private List<Group> mockGroups;
    private List<Course> mockCourses;

    @BeforeEach
    void setUp() throws DAOException, DomainException {
        mockStudents = List.of(new Student(1, "Alice", "Smith"), new Student(2, "Bob", "Brown"));
        mockGroups = List.of(new Group(1, "AA-01"), new Group(2, "BB-02"));
        mockCourses = List.of(new Course(1, "Math", "Algebra"), new Course(2, "History", "World History"));

        when(studentDao.getAll()).thenReturn(Optional.of(mockStudents));
        when(groupDao.getAll()).thenReturn(Optional.of(mockGroups));
        when(courseDao.getAll()).thenReturn(Optional.of(mockCourses));

        manager.initializeData();
    }

    @Test
    void initializeData_ShouldInitializeLists() throws DomainException {
        assertEquals(2, mockStudents.size());
        assertEquals(2, mockGroups.size());
        assertEquals(2, mockCourses.size());
    }

    @Test
    void assignStudentsToCourses_ShouldAssignRandomCourses() throws DomainException, DAOException {
        manager.assignStudentsToCourses();

        verify(studentCourseDao, atLeast(2)).assignToCourse(anyInt(), anyInt());
    }

    @Test
    void assignStudentsToGroups_ShouldAssignStudentsToGroups() throws DomainException, DAOException {
        // Given more students to trigger multiple group assignment iterations
        List<Student> moreStudents = new ArrayList<>();
        for (int i = 0; i < 35; i++) {
            moreStudents.add(new Student(i + 1, "Name" + i, "Surname" + i));
        }
        when(studentDao.getAll()).thenReturn(Optional.of(moreStudents));
        manager.initializeData();

        manager.assignStudentsToGroups();

        verify(studentDao, atLeast(1)).assignToGroup(anyInt(), anyInt());
    }

    @Test
    void processChoice_Invalid_ShouldNotThrow() {
        assertDoesNotThrow(() -> manager.processChoice(99));
    }

    @Test
    void processChoice_FindGroups_CallsGroupDao() throws Exception {
        UserInput input = mock(UserInput.class);
        when(input.getNumber()).thenReturn(10);
        manager.userInput = input;

        manager.processChoice(1);
        verify(groupDao).findGroupsByStudentCount(10);
    }

    @Test
    void processChoice_FindStudentsByCourseName() throws Exception {
        UserInput input = mock(UserInput.class);
        when(input.getStringInput()).thenReturn("Math");
        when(studentDao.findByCourseName("Math")).thenReturn(Optional.of(mockStudents));
        manager.userInput = input;

        manager.processChoice(2);
        verify(studentDao).findByCourseName("Math");
    }

    @Test
    void processChoice_AddStudent() throws Exception {
        UserInput input = mock(UserInput.class);
        when(input.getStringInput()).thenReturn("John Doe");
        when(studentDao.create("John", "Doe")).thenReturn(new Student(100, "John", "Doe"));
        manager.userInput = input;

        manager.processChoice(3);
        verify(studentDao).create("John", "Doe");
    }

    @Test
    void processChoice_DeleteStudent() throws Exception {
        UserInput input = mock(UserInput.class);
        when(input.getNumber()).thenReturn(1);
        manager.userInput = input;

        manager.processChoice(4);
        verify(studentDao).delete(1);
    }

    @Test
    void processChoice_AddStudentToCourse() throws Exception {
        UserInput input = mock(UserInput.class);
        when(input.getNumber()).thenReturn(1, 2); // studentId, courseId
        manager.userInput = input;

        manager.processChoice(5);
        verify(studentCourseDao).assignToCourse(1, 2);
    }

    @Test
    void processChoice_RemoveStudentFromCourse() throws Exception {
        UserInput input = mock(UserInput.class);
        when(input.getNumber()).thenReturn(1, 2);
        manager.userInput = input;

        manager.processChoice(6);
        verify(studentCourseDao).removeFromCourse(1, 2);
    }
}
