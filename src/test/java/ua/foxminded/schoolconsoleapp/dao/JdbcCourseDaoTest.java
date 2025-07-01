package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.schoolconsoleapp.service.Course;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
        scripts = {"classpath:clear_tables.sql", "classpath:course_sample_data.sql"},
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class JdbcCourseDaoTest {

    @Autowired
    private CourseDao courseDao;

    @Test
    void create_ShouldInsertAndReturnCourse() throws Exception {
        Course course = courseDao.create("Physics", "Physics Course");
        assertNotNull(course);
        assertEquals("Physics", course.getName());
        assertEquals("Physics Course", course.getDescription());
    }

    @Test
    void getByID_ShouldReturnCorrectCourse() throws Exception {
        Optional<Course> fetched = courseDao.getByID(1);
        assertEquals("Mathematics", fetched.get().getName());
        assertEquals("Description for Mathematics", fetched.get().getDescription());
    }

    @Test
    void getByID_ShouldReturnEmptyCourse_WhenNotFound() throws Exception {
        Optional<Course> course = courseDao.getByID(2);
        assertTrue(course.isEmpty());
    }

    @Test
    void update_ShouldChangeCourseDetails() throws Exception {
        Course updated = courseDao.update(1, "Mathematics", "Updated description for Mathematics");
        assertEquals("Mathematics", updated.getName());
        assertEquals("Updated description for Mathematics", updated.getDescription());
    }

    @Test
    void delete_ShouldRemoveCourse() throws Exception {
        Course course = courseDao.create("Temporary", "To be deleted");
        courseDao.delete(course.getId());
        Optional<Course> deleted = courseDao.getByID(course.getId());
        assertTrue(deleted.isEmpty());
    }

    @Test
    void findByName_ShouldReturnMatchingCourse() throws Exception {
        Optional<Course> course = courseDao.findByName("Mathematics");
        assertTrue(course.isPresent());
        assertEquals("Mathematics", course.get().getName());
    }
}
