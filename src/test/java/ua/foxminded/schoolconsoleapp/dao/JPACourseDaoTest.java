package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.jpa.JPACourseDao;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = {JPACourseDao.class}))
@Sql(scripts = "/sql/create_tables.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
class JPACourseDaoTest {


    @Autowired
    private CourseDao courseDao;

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
    void create_WithNullName_ShouldThrowDAOException() {
        testCourse.setName(null);
        assertThrows(DAOException.class, () -> courseDao.create(testCourse));
    }

    @Test
    @Sql(scripts = {"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void getById_WithExistingId_ShouldReturnCourse() throws DAOException {
        Optional<CourseEntity> found = courseDao.getByID(1);

        assertTrue(found.isPresent());
        assertEquals("Mathematics", found.get().getName());
    }

    @Test
    void getById_WithNonexistentId_ShouldReturnEmpty() throws DAOException {
        Optional<CourseEntity> found = courseDao.getByID(999);
        assertFalse(found.isPresent());
    }

    @Test
    @Sql(scripts = {"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void findByName_WithExistingName_ShouldReturnCourse() throws DAOException {
        Optional<List<CourseEntity>> found = courseDao.findByName("Mathematics");

        assertTrue(found.isPresent());
        assertEquals("Mathematics", found.get().get(0).getName());
    }

    @Test
    void findByName_WithNonexistentName_ShouldReturnEmpty() throws DAOException {
        Optional<List<CourseEntity>> found = courseDao.findByName("Nonexistent Course");
        assertTrue(found.isPresent());
        assertTrue(found.get().isEmpty());
    }

    @Test
    @Sql(scripts = {"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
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
    void update_NonexistentCourse_ShouldThrowDAOException() {
        CourseEntity nonexistent = new CourseEntity();
        nonexistent.setId(999);
        nonexistent.setName("Valid Name");
        nonexistent.setDescription("Valid Description");

        assertThrows(DAOException.class, () -> courseDao.update(nonexistent));
    }

    @Test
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
