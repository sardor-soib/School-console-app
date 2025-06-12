package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.h2.jdbcx.JdbcDataSource;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StudentCourseDaoImplTest {

	private StudentCourseDaoImpl dao;

	@BeforeAll
	static void initDatabase() throws Exception {
		
		JdbcDataSource testDataSource = new JdbcDataSource();
		testDataSource.setURL("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
		testDataSource.setUser("sa");
		testDataSource.setPassword("");
		
		DatabaseManager.setDataSource(testDataSource);
		

		String testSql = "DROP TABLE IF EXISTS students, courses, students_courses;"
				+"CREATE TABLE IF NOT EXISTS students (student_id INT PRIMARY KEY, first_name VARCHAR(50), last_name VARCHAR(50));"
				+ "CREATE TABLE IF NOT EXISTS courses (course_id INT PRIMARY KEY, course_name VARCHAR(100));"
				+ "CREATE TABLE IF NOT EXISTS students_courses (student_id INT, course_id INT, PRIMARY KEY (student_id, course_id));"
				+ "INSERT INTO students VALUES (1, 'John', 'Doe');" + "INSERT INTO courses VALUES (1, 'Math');";

		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(testSql)) {
			statement.executeUpdate();
		}
	}

	@BeforeEach
	void setUp() {
		dao = new StudentCourseDaoImpl();
	}

	@Test
	void assignToCourse_ShouldInsertRelation() throws Exception {
		dao.assignToCourse(1, 1);
		assertTrue(dao.isAssignedToCourse(1, 1));
	}

	@Test
	void removeFromCourse_ShouldDeleteRelation() throws Exception {
		dao.assignToCourse(1, 1); // ensure it's there
		dao.removeFromCourse(1, 1);
		assertFalse(dao.isAssignedToCourse(1, 1));
	}

	@Test
	void isAssignedToCourse_ShouldReturnFalse_WhenNoEntry() throws Exception {
		assertFalse(dao.isAssignedToCourse(999, 999));
	}
}
