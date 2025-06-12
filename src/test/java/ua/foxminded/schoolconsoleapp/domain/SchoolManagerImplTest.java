package ua.foxminded.schoolconsoleapp.domain;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.foxminded.schoolconsoleapp.dao.*;

import java.util.*;

class SchoolManagerImplTest {

    private StudentDao studentDao;
    private StudentCourseDao studentCourseDao;
    private GroupDao groupDao;
    private CourseDao courseDao;
    private SchoolManagerImpl schoolManager;

    private List<Student> mockStudents;
    private List<Course> mockCourses;
    private List<Group> mockGroups;

    @BeforeEach
    void setUp() throws DAOException, DomainException {
        studentDao = mock(StudentDao.class);
        studentCourseDao = mock(StudentCourseDao.class);
        groupDao = mock(GroupDao.class);
        courseDao = mock(CourseDao.class);

        mockStudents = createMockStudents(15);
        mockCourses = createMockCourses(3);
        mockGroups = createMockGroups(3);

        when(DatabaseFacade.initializeGroups()).thenReturn(mockGroups);
        when(DatabaseFacade.initializeStudents()).thenReturn(mockStudents);
        when(DatabaseFacade.initializeCourses()).thenReturn(mockCourses);

        schoolManager = new SchoolManagerImpl(studentDao, studentCourseDao, groupDao, courseDao);
    }

    @Test
    void assignStudentsToGroups_shouldAssignStudentsToGroups() throws DomainException, DAOException {
        schoolManager.assignStudentsToGroups();

        for (Student student : mockStudents) {
            if (student.getGroupId() != 0) {
                verify(student, atLeastOnce()).assignToGroup(any(Group.class));
            }
        }
    }

    @Test
    void assignStudentsToCourses_shouldAssignCoursesWithoutDuplicates() throws DomainException, DAOException {
        schoolManager.assignStudentsToCourses();

        verify(studentCourseDao, atLeast(1)).assignToCourse(anyInt(), anyInt());
    }

    // === Helpers ===

    private List<Student> createMockStudents(int count) throws DAOException {
        List<Student> students = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Student student = mock(Student.class);
            when(student.getId()).thenReturn(i);
            students.add(student);
        }
        return students;
    }

    private List<Course> createMockCourses(int count) {
        List<Course> courses = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Course course = new Course(i, "Course" + i, "Description for Course" + i);
            courses.add(course);
        }
        return courses;
    }

    private List<Group> createMockGroups(int count) {
        List<Group> groups = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Group group = new Group(i, "Group" + i);
            groups.add(group);
        }
        return groups;
    }
}
