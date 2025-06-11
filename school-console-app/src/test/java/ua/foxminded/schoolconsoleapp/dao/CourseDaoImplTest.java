package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.foxminded.schoolconsoleapp.domain.Course;

class CourseDaoImplTest {

    private CourseDaoImpl dao;

    @BeforeAll
    static void initDatabase() throws Exception {
        String testSql =
            "CREATE TABLE IF NOT EXISTS courses (" +
            "course_id INT PRIMARY KEY AUTO_INCREMENT, " +
            "course_name VARCHAR(100), " +
            "course_description VARCHAR(255));" +

            "INSERT INTO courses (course_name, course_description) VALUES " +
            "('Math', 'Mathematics Course')," +
            "('History', 'History Course');";

        try (Connection connection = DaoFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(testSql)) {
            statement.executeUpdate();
        }
    }

    @BeforeEach
    void setUp() {
        dao = new CourseDaoImpl();
    }

    @Test
    void create_ShouldInsertAndReturnCourse() throws Exception {
        Course course = dao.create("Physics", "Physics Course");
        assertNotNull(course);
        assertEquals("Physics", course.getName());
        assertEquals("Physics Course", course.getDescription());
    }

    @Test
    void getByID_ShouldReturnCorrectCourse() throws Exception {
        Course course = dao.create("Chemistry", "Chemistry Course");
        Course fetched = dao.getByID(course.getId());
        assertEquals(course.getName(), fetched.getName());
        assertEquals(course.getDescription(), fetched.getDescription());
    }

    @Test
    void getByID_ShouldReturnEmptyCourse_WhenNotFound() throws Exception {
        Course course = dao.getByID(9999);
        assertEquals(0, course.getId());
        assertEquals("", course.getName());
        assertEquals("", course.getDescription());
    }

    @Test
    void update_ShouldChangeCourseDetails() throws Exception {
        Course course = dao.create("Biology", "Old Description");
        Course updated = dao.update(course.getId(), "Biology", "New Description");
        assertEquals("Biology", updated.getName());
        assertEquals("New Description", updated.getDescription());
    }

    @Test
    void delete_ShouldRemoveCourse() throws Exception {
        Course course = dao.create("Temporary", "To be deleted");
        dao.delete(course.getId());
        Course deleted = dao.getByID(course.getId());
        assertEquals(0, deleted.getId());
    }

    @Test
    void findByNameCriteria_ShouldReturnMatchingCourses() throws Exception {
        dao.create("Math Advanced", "Advanced Math");
        dao.create("Math Basics", "Basic Math");
        List<Course> courses = dao.findByNameCriteria("Math");
        assertTrue(courses.size() >= 2);
        assertTrue(courses.stream().allMatch(c -> c.getName().contains("Math")));
    }
}
