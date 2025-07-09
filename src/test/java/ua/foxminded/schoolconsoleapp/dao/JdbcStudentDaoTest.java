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
import ua.foxminded.schoolconsoleapp.dao.group.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.student.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.student.StudentEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@Sql(scripts = "/sql/create_tables.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
class JdbcStudentDaoTest {

    @Autowired
    private StudentDao studentDao;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private StudentEntity testStudent;
    private GroupEntity testGroup;

    @BeforeEach
    void setUp() {
        testStudent = new StudentEntity();
        testStudent.setId(1);
        testStudent.setFirstName("Alice");
        testStudent.setLastName("Smith");

        testGroup = new GroupEntity();
        testGroup.setId(1);
        testGroup.setName("AA-01");
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void create_ShouldCreateNewStudent() throws DAOException {
        StudentEntity created = studentDao.create(testStudent);

        assertNotNull(created);
        assertTrue(created.getId() > 0);
        assertEquals(testStudent.getFirstName(), created.getFirstName());
        assertEquals(testStudent.getLastName(), created.getLastName());

        // Verify in database
        Optional<StudentEntity> fromDb = studentDao.getByID(created.getId());
        assertTrue(fromDb.isPresent());
        assertEquals(created.getFirstName(), fromDb.get().getFirstName());
        assertEquals(created.getLastName(), fromDb.get().getLastName());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql"})
    void getByID_WithExistingStudent_ShouldReturnStudent() throws DAOException {
        Optional<StudentEntity> found = studentDao.getByID(1);

        assertTrue(found.isPresent());
        assertEquals("Alice", found.get().getFirstName());
        assertEquals("Smith", found.get().getLastName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void getByID_WithNonexistentStudent_ShouldReturnEmpty() throws DAOException {
        Optional<StudentEntity> found = studentDao.getByID(999);
        assertFalse(found.isPresent());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql"})
    void findByName_WithExistingName_ShouldReturnMatchingStudents() throws DAOException {
        Optional<List<StudentEntity>> found = studentDao.findByName("Alice", "Smith");

        assertTrue(found.isPresent());
        assertFalse(found.get().isEmpty());
        assertEquals("Alice", found.get().get(0).getFirstName());
        assertEquals("Smith", found.get().get(0).getLastName());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_courses.sql", "/sql/sample_students_courses.sql"})
    void findByCourseName_WithEnrolledStudents_ShouldReturnStudents() throws DAOException {
        Optional<List<StudentEntity>> found = studentDao.findByCourseName("Mathematics");

        assertTrue(found.isPresent());
        assertFalse(found.get().isEmpty());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_courses.sql"})
    void findByCourseName_WithNoEnrolledStudents_ShouldReturnEmpty() throws DAOException {
        Optional<List<StudentEntity>> found = studentDao.findByCourseName("Mathematics");
        assertTrue(found.isEmpty() || found.get().isEmpty());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql"})
    void getAll_WithExistingStudents_ShouldReturnAllStudents() throws DAOException {
        Optional<List<StudentEntity>> all = studentDao.getAll();

        assertTrue(all.isPresent());
        assertFalse(all.get().isEmpty());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void getAll_WithNoStudents_ShouldReturnEmpty() throws DAOException {
        Optional<List<StudentEntity>> all = studentDao.getAll();
        assertTrue(all.isEmpty() || all.get().isEmpty());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql"})
    void update_ExistingStudent_ShouldModifyStudent() throws DAOException {
        StudentEntity toUpdate = new StudentEntity();
        toUpdate.setId(1);
        toUpdate.setFirstName("Jane");
        toUpdate.setLastName("Smith");

        StudentEntity updated = studentDao.update(toUpdate);

        assertNotNull(updated);
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());

        // Verify in database
        Optional<StudentEntity> fromDb = studentDao.getByID(1);
        assertTrue(fromDb.isPresent());
        assertEquals("Jane", fromDb.get().getFirstName());
        assertEquals("Smith", fromDb.get().getLastName());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_groups.sql"})
    void assignToGroup_ShouldUpdateStudentGroup() throws DAOException {
        studentDao.assignToGroup(testStudent, testGroup);
        assertTrue(studentDao.isAssignedToGroup(testStudent, testGroup));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql", "/sql/sample_groups.sql"})
    void isAssignedToGroup_WithUnassignedStudent_ShouldReturnFalse() throws DAOException {
        assertFalse(studentDao.isAssignedToGroup(testStudent, testGroup));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_students.sql"})
    void delete_ExistingStudent_ShouldRemoveStudent() throws DAOException {
        StudentEntity toDelete = new StudentEntity();
        toDelete.setId(1);

        studentDao.delete(toDelete);

        Optional<StudentEntity> found = studentDao.getByID(1);
        assertFalse(found.isPresent());
    }
}