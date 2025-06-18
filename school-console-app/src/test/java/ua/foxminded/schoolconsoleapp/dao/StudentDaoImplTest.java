package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.*;

import ua.foxminded.schoolconsoleapp.domain.Student;

class StudentDaoImplTest {

	private StudentDaoImpl studentDao;
	private StudentCourseDaoImpl studentCourseDao;

	@BeforeAll
	static void initDatabase() throws Exception {
		DatabaseFacade.initializeTables();
	}

	@BeforeEach
	void setUp() throws Exception {
		studentDao = new StudentDaoImpl();
		studentCourseDao = new StudentCourseDaoImpl();

		String seedSql = String.join(" ", "DELETE FROM students;", "DELETE FROM courses;",
				"INSERT INTO courses (course_id, course_name) VALUES (1, 'Math');");

		try (Connection connection = DaoFactory.getConnection(); Statement statement = connection.createStatement()) {
			statement.executeUpdate(seedSql);
		}
	}

	@Test
	void createAndGetById_ShouldCreateAndFetchStudent() throws DAOException {
		Student created = studentDao.create("Alice", "Smith");
		assertNotNull(created);
		assertTrue(created.getId() > 0);

		Student fetched = studentDao.getByID(created.getId());
		assertEquals("Alice", fetched.getFirstName());
		assertEquals("Smith", fetched.getLastName());
	}

	@Test
	void findByNameCriteria_ShouldReturnMatchingStudents() throws DAOException {
		studentDao.create("Charlie", "Brown");
		List<Student> found = studentDao.findByNameCriteria("Charlie");
		assertFalse(found.isEmpty());
		assertTrue(found.stream().anyMatch(s -> s.getFirstName().contains("Charlie")));
	}

	@Test
	void update_ShouldChangeStudentName() throws DAOException {
		Student created = studentDao.create("Old", "Name");
		Student updated = studentDao.update(created.getId(), "New", "Surname");
		assertEquals("New", updated.getFirstName());
		assertEquals("Surname", updated.getLastName());
	}

	@Test
	void delete_ShouldRemoveStudent() throws DAOException {
		Student created = studentDao.create("Temp", "Student");
		studentDao.delete(created.getId());

		Student fetched = studentDao.getByID(created.getId());
		assertEquals("", fetched.getFirstName());
		assertEquals("", fetched.getLastName());
	}

	@Test
	void findStudentsByCourseName_ShouldReturnStudentsEnrolledInCourse() throws Exception {
		Student created = studentDao.create("Alice", "Smith");
		studentCourseDao.assignToCourse(created.getId(), 1);
		List<Student> students = studentDao.findStudentsByCourseName("Math");
		assertNotNull(students);
		assertFalse(students.isEmpty());
		assertEquals("Alice", students.get(0).getFirstName());
	}

	@Test
	void findStudentsByCourseName_ShouldReturnEmptyListForUnknownCourse() throws Exception {
		List<Student> students = studentDao.findStudentsByCourseName("UnknownCourse");
		assertNotNull(students);
		assertTrue(students.isEmpty());
	}
}
