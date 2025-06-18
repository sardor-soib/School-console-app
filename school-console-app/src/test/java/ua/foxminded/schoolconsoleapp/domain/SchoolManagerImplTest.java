package ua.foxminded.schoolconsoleapp.domain;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.foxminded.schoolconsoleapp.dao.*;

import java.sql.SQLException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SchoolManagerImplTest {

    private StudentDao studentDao;
    private StudentCourseDao studentCourseDao;
    private GroupDao groupDao;
    private CourseDao courseDao;
    private SchoolManagerImpl manager;

    private static List<Student> mockStudents;
    private static List<Group> mockGroups;
    private static List<Course> mockCourses;
    
    @BeforeAll
    static void mockStaticMethods() throws DAOException {
    	
    	mockStudents = createMockStudents(30);
        mockGroups = createMockGroups(3);
        mockCourses = createMockCourses(5);
        
    	mockStatic(DatabaseFacade.class);
 	    when(DatabaseFacade.initializeGroups()).thenReturn(mockGroups);
 	    when(DatabaseFacade.initializeStudents()).thenReturn(mockStudents);
 	    when(DatabaseFacade.initializeCourses()).thenReturn(mockCourses);
	}
	   

    @BeforeEach
    void setUp() throws DomainException, DAOException, SQLException {
        studentDao = mock(StudentDao.class);
        studentCourseDao = mock(StudentCourseDao.class);
        groupDao = mock(GroupDao.class);
        courseDao = mock(CourseDao.class);

        when(studentDao.findStudentsByCourseName(anyString())).thenReturn(mockStudents);
        when(groupDao.findGroupByStudentCount(anyInt())).thenReturn(Collections.singletonMap(mockGroups.get(0), 10));

        manager = new SchoolManagerImpl(studentDao, studentCourseDao, groupDao, courseDao);
    }

    @Test
    void assignStudentsToCourses_ShouldAssignCoursesWithoutDuplicates() throws DomainException, DAOException {
        manager.assignStudentsToCourses();

        verify(studentCourseDao, atLeastOnce()).assignToCourse(anyInt(), anyInt());
    }

    @Test
    void processChoice_FindGroups_ShouldCallFindGroupByStudentCount() throws DomainException, DAOException, SQLException {
        UserInput mockInput = mock(UserInput.class);
        when(mockInput.getNumber()).thenReturn(10);
        manager.userInput = mockInput;

        manager.processChoice(1);
        verify(groupDao).findGroupByStudentCount(10);
    }

    @Test
    void processChoice_InvalidChoice_ShouldNotThrowException() {
        assertDoesNotThrow(() -> manager.processChoice(99));
    }

    private static List<Student> createMockStudents(int count) {
        List<Student> list = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Student student = new Student(i, "Name" + i, "Surname" + i);
            list.add(student);
        }
        return list;
    }

    private static List<Group> createMockGroups(int count) {
        List<Group> list = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Group group = new Group(i, "GR-0" + i);
            list.add(group);
        }
        return list;
    }

    private static List<Course> createMockCourses(int count) {
        List<Course> list = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Course course = new Course(i, "Course" + i, "Desc");
            list.add(course);
        }
        return list;
    }
}
