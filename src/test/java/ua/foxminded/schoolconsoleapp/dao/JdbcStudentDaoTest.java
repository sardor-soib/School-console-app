package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.schoolconsoleapp.service.Student;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = {"classpath:clear_tables.sql", "classpath:student_sample_data.sql", "classpath:course_sample_data.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class JdbcStudentDaoTest {

    @Autowired
    private StudentDao studentDao;

    @Autowired
    private StudentCourseDao studentCourseDao;

    @Test
    void createAndGetById_ShouldCreateAndFetchStudent() throws DAOException {
        Student created = studentDao.create("Den", "Brown");
        assertNotNull(created);
        assertTrue(created.getId() > 0);

        Optional<Student> fetched = studentDao.getByID(created.getId());
        assertEquals("Den", fetched.get().getFirstName());
        assertEquals("Brown", fetched.get().getLastName());
    }

    @Test
    void findByName_ShouldReturnMatchingStudents() throws DAOException {
        Optional<List<Student>> found = studentDao.findByName("Alice", "Smith");
        assertFalse(found.isEmpty());
        assertTrue(found.get().get(0).getFirstName().contains("Alice"));
    }

    @Test
    void update_ShouldChangeStudentName() throws DAOException {
        Student updated = studentDao.update(1, "Den", "Brown");
        assertEquals("Den", updated.getFirstName());
        assertEquals("Brown", updated.getLastName());
    }

    @Test
    void delete_ShouldRemoveStudent() throws DAOException {
        studentDao.delete(1);

        Optional<Student> fetched = studentDao.getByID(1);
        assertTrue(fetched.isEmpty());
    }

    @Test
    void findStudentsByCourseName_ShouldReturnStudentsEnrolledInCourse() throws Exception {
        Student created = studentDao.create("Alice", "Smith");
        studentCourseDao.assignToCourse(created.getId(), 1);
        Optional<List<Student>> students = studentDao.findByCourseName("Mathematics");
        assertNotNull(students);
        assertFalse(students.isEmpty());
        assertEquals("Alice", students.get().get(0).getFirstName());
    }

    @Test
    void findStudentsByCourseName_ShouldReturnEmptyListForUnknownCourse() throws Exception {
        Optional<List<Student>> students = studentDao.findByCourseName("UnknownCourse");
        assertTrue(students.isEmpty());
    }
}
