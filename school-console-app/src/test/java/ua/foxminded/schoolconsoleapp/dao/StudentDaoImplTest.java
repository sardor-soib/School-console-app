package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import ua.foxminded.schoolconsoleapp.domain.Student;
import java.util.List;

class StudentDaoImplTest {

    private StudentDaoImpl studentDao;

    @BeforeEach
    void setUp() {
        studentDao = new StudentDaoImpl();
    }

    @Test
    void createAndGetById() throws DAOException {
        Student created = studentDao.create("John", "Doe");
        assertNotNull(created);
        assertTrue(created.getId() > 0);

        Student fetched = studentDao.getByID(created.getId());
        assertEquals("John", fetched.getFirstName());
        assertEquals("Doe", fetched.getLastName());
    }

    @Test
    void findByNameCriteria() throws DAOException {
        studentDao.create("Alice", "Smith");
        List<Student> found = studentDao.findByNameCriteria("Alice");
        assertFalse(found.isEmpty());
        assertTrue(found.stream().anyMatch(s -> s.getFirstName().contains("Alice")));
    }

    @Test
    void update() throws DAOException {
        Student created = studentDao.create("Old", "Name");
        Student updated = studentDao.update(created.getId(), "New", "Name");
        assertEquals("New", updated.getFirstName());
        assertEquals("Name", updated.getLastName());
    }

    @Test
    void delete() throws DAOException {
        Student created = studentDao.create("ToDelete", "Student");
        studentDao.delete(created.getId());
        Student fetched = studentDao.getByID(created.getId());
        assertEquals("", fetched.getFirstName());
        assertEquals("", fetched.getLastName());
    }

    @Test
    void findStudentsByCourseName() throws Exception {
        List<Student> students = studentDao.findStudentsByCourseName("Math");
        assertNotNull(students); // if there is no course in DB, should return empty list, not null
    }
}

