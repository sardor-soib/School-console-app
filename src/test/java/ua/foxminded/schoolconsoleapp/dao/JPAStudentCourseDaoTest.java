package ua.foxminded.schoolconsoleapp.dao;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.jpa.JPAStudentCourseDao;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = {JPAStudentCourseDao.class}))
@Sql(scripts = "/sql/create_tables.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
class JPAStudentCourseDaoTest {

    @Autowired
    private StudentCourseDao studentCourseDao;

    @Autowired
    private EntityManager em;

    private StudentEntity student;
    private CourseEntity course;

    @BeforeEach
    void setUp() {
        student = new StudentEntity();
        student.setId(1);
        student.setFirstName("John");
        student.setLastName("Doe");

        course = new CourseEntity();
        course.setId(1);
        course.setName("Mathematics");
        course.setDescription("Mathematics course");
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void isAssignedToCourse_WhenStudentNotAssigned_ShouldReturnFalse() throws DAOException {
        boolean result = studentCourseDao.isAssignedToCourse(student, course);
        assertFalse(result);
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void isAssignedToCourse_WhenStudentAssigned_ShouldReturnTrue() throws DAOException {
        // Arrange
        em.createNativeQuery("insert into students_courses (student_id, course_id) values (?, ?)")
                .setParameter(1, student.getId())
                .setParameter(2, course.getId()).executeUpdate();

        // Act
        boolean result = studentCourseDao.isAssignedToCourse(student, course);

        // Assert
        assertTrue(result);
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void assignToCourse_WhenNotAssigned_ShouldAssignSuccessfully() throws DAOException {
        // Act
        studentCourseDao.assignToCourse(student, course);

        // Assert
        boolean isAssigned = studentCourseDao.isAssignedToCourse(student, course);
        assertTrue(isAssigned);
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void removeFromCourse_WhenAssigned_ShouldRemoveSuccessfully() throws DAOException {
        // Arrange
        studentCourseDao.assignToCourse(student, course);

        // Act
        studentCourseDao.removeFromCourse(student, course);

        // Assert
        boolean isAssigned = studentCourseDao.isAssignedToCourse(student, course);
        assertFalse(isAssigned);
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void removeFromCourse_WhenNotAssigned_ShouldNotThrowException() {
        assertDoesNotThrow(() -> studentCourseDao.removeFromCourse(student, course));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void assignToCourse_WhenStudentDoesNotExist_ShouldThrowDAOException() {
        student.setId(999);
        assertThrows(DAOException.class, () -> studentCourseDao.assignToCourse(student, course));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql"})
    void assignToCourse_WhenCourseDoesNotExist_ShouldThrowDAOException() {
        course.setId(999);
        assertThrows(DAOException.class, () -> studentCourseDao.assignToCourse(student, course));
    }
}