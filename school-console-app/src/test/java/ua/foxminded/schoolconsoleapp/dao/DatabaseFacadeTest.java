package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.Statement;
import java.util.List;

import ua.foxminded.schoolconsoleapp.domain.*;

class DatabaseFacadeTest {

    @BeforeEach
    void resetDatabase() throws Exception {
        try (Connection connection = DaoFactory.getConnection(); 
        		Statement statement = connection.createStatement()) {
        	statement.execute("DROP TABLE IF EXISTS students_courses, students, courses, groups CASCADE;");
        }
    }

    @Test
    void initializeTables_ShouldCreateTablesWithoutException() {
        assertDoesNotThrow(() -> DatabaseFacade.initializeTables());
    }

    @Test
    void initializeGroups_ShouldCreate10Groups() throws DAOException {
        DatabaseFacade.initializeTables();
        List<Group> groups = DatabaseFacade.initializeGroups();
        assertEquals(10, groups.size());
        assertTrue(groups.get(0).getName().matches("[A-Z]{2}-\\d{2}"));
    }

    @Test
    void initializeCourses_ShouldCreate10Courses() throws DAOException {
        DatabaseFacade.initializeTables();
        List<Course> courses = DatabaseFacade.initializeCourses();
        assertEquals(10, courses.size());
        assertTrue(courses.get(0).getName().length() > 0);
    }

    @Test
    void initializeStudents_ShouldCreate200Students() throws DAOException {
        DatabaseFacade.initializeTables();
        DatabaseFacade.initializeGroups();
        List<Student> students = DatabaseFacade.initializeStudents();
        assertEquals(200, students.size());
        assertNotNull(students.get(0).getFirstName());
    }
}
