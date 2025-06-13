package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.Statement;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StudentCourseDaoImplTest {

    private StudentCourseDaoImpl dao;

    @BeforeAll
    static void initDatabase() throws Exception {
        DatabaseFacade.initializeTables();
    }

    @BeforeEach
    void setUp() throws Exception {
        dao = new StudentCourseDaoImpl();

        String resetAndSeedSql = String.join(" ",
            "DELETE FROM students_courses;",
            "DELETE FROM students;",
            "DELETE FROM courses;",
            "INSERT INTO students (student_id, first_name, last_name) VALUES (1, 'John', 'Doe');",
            "INSERT INTO courses (course_id, course_name) VALUES (1, 'Math'), (2, 'History');"
        );

        try (Connection connection = DaoFactory.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(resetAndSeedSql);
        }
    }

    @Test
    void assignToCourse_ShouldInsertRelation() throws Exception {
        dao.assignToCourse(1, 1);
        assertTrue(dao.isAssignedToCourse(1, 1));
    }

    @Test
    void assignToCourse_ShouldNotThrow_WhenReassigningSameStudentCourse() throws Exception {
        dao.assignToCourse(1, 1);
        assertDoesNotThrow(() -> dao.assignToCourse(1, 1));
    }

    @Test
    void removeFromCourse_ShouldDeleteRelation() throws Exception {
        dao.assignToCourse(1, 1);
        dao.removeFromCourse(1, 1);
        assertFalse(dao.isAssignedToCourse(1, 1));
    }

    @Test
    void isAssignedToCourse_ShouldReturnFalse_WhenNoEntry() throws Exception {
        assertFalse(dao.isAssignedToCourse(999, 999));
    }

    @Test
    void isAssignedToCourse_ShouldReturnTrue_WhenRelationExists() throws Exception {
        dao.assignToCourse(1, 2);
        assertTrue(dao.isAssignedToCourse(1, 2));
    }

    @Test
    void removeFromCourse_ShouldNotThrow_WhenRelationDoesNotExist() throws Exception {
        assertDoesNotThrow(() -> dao.removeFromCourse(1, 2));
    }
}
