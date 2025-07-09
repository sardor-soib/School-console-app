package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.TestcontainersConfiguration;
import ua.foxminded.schoolconsoleapp.dao.course.CourseDao;
import ua.foxminded.schoolconsoleapp.dao.course.CourseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@Sql(scripts = "/sql/create_tables.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
class JdbcCourseDaoTest {

    @Autowired
    private CourseDao courseDao;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private CourseEntity testCourse;

    @BeforeEach
    void setUp() {
        testCourse = new CourseEntity();
        testCourse.setName("Test Course");
        testCourse.setDescription("Test Description");
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void create_WithValidData_ShouldCreateNewCourse() throws DAOException {
        CourseEntity created = courseDao.create(testCourse);

        assertNotNull(created);
        assertTrue(created.getId() > 0);
        assertEquals(testCourse.getName(), created.getName());
        assertEquals(testCourse.getDescription(), created.getDescription());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void create_WithNullName_ShouldThrowDAOException() {
        testCourse.setName(null);
        assertThrows(DAOException.class, () -> courseDao.create(testCourse));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void getById_WithExistingId_ShouldReturnCourse() throws DAOException {
        Optional<CourseEntity> found = courseDao.getByID(1);

        assertTrue(found.isPresent());
        assertEquals("Mathematics", found.get().getName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void getById_WithNonexistentId_ShouldReturnEmpty() throws DAOException {
        Optional<CourseEntity> found = courseDao.getByID(999);
        assertFalse(found.isPresent());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void findByName_WithExistingName_ShouldReturnCourse() throws DAOException {
        Optional<CourseEntity> found = courseDao.findByName("Mathematics");

        assertTrue(found.isPresent());
        assertEquals("Mathematics", found.get().getName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void findByName_WithNonexistentName_ShouldReturnEmpty() throws DAOException {
        Optional<CourseEntity> found = courseDao.findByName("Nonexistent Course");
        assertFalse(found.isPresent());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void getAll_WithExistingCourses_ShouldReturnAllCourses() throws DAOException {
        Optional<List<CourseEntity>> courses = courseDao.getAll();

        assertTrue(courses.isPresent());
        assertFalse(courses.get().isEmpty());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void getAll_WithNoCourses_ShouldReturnEmptyList() throws DAOException {
        Optional<List<CourseEntity>> courses = courseDao.getAll();

        assertTrue(courses.isPresent());
        assertTrue(courses.get().isEmpty());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void update_WithValidData_ShouldModifyExistingCourse() throws DAOException {
        CourseEntity toUpdate = new CourseEntity();
        toUpdate.setId(1);
        toUpdate.setName("Updated Course");
        toUpdate.setDescription("Updated Description");

        CourseEntity updated = courseDao.update(toUpdate);

        assertNotNull(updated);
        assertEquals("Updated Course", updated.getName());
        assertEquals("Updated Description", updated.getDescription());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void update_NonexistentCourse_ShouldThrowDAOException() {
        CourseEntity nonexistent = new CourseEntity();
        nonexistent.setId(999);
        nonexistent.setName("Valid Name");
        nonexistent.setDescription("Valid Description");

        assertThrows(DAOException.class, () -> courseDao.update(nonexistent));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void delete_ExistingCourse_ShouldRemoveCourse() throws DAOException {
        CourseEntity toDelete = new CourseEntity();
        toDelete.setId(1);

        courseDao.delete(toDelete);

        Optional<CourseEntity> found = courseDao.getByID(1);
        assertFalse(found.isPresent());
    }


    @Test
    void delete_NonexistentCourse_ShouldNotThrowException() {
        CourseEntity nonexistent = new CourseEntity();
        nonexistent.setId(999);

        assertDoesNotThrow(() -> courseDao.delete(nonexistent));
    }
}
