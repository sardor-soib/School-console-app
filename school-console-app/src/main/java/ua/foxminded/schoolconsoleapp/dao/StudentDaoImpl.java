package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.domain.Student;

public class StudentDaoImpl implements StudentDao {

	private static Logger logger = LoggerFactory.getLogger(StudentDaoImpl.class);
	private static final String STUDENT_ID = "student_id";
	private static final String FIRST_NAME = "first_name";
	private static final String LAST_NAME = "last_name";

	public Student create(String firstName, String lastName) throws DAOException {

		String sql = "INSERT INTO students (first_name, last_name) values (?, ?);";
		ResultSet resultSet = null;
		Student student = null;

		logger.trace("Creating student: {} {}", firstName, lastName);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, firstName);
			statement.setString(2, lastName);
			statement.executeUpdate();
			resultSet = statement.getGeneratedKeys();
			resultSet.next();
			student = new Student(resultSet.getInt(STUDENT_ID), firstName, lastName);
			logger.trace("Student created with ID: {}", student.getId());
		} catch (SQLException e) {
			logger.error("Error creating student", e);
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Cannot close ResultSet", e);
			}
		}
		return student; // Returns the created student with ID
	}

	public Student getByID(int id) throws DAOException {
		String sql = "SELECT student_id, first_name, last_name FROM students WHERE student_id = ?";
		ResultSet resultSet = null;

		logger.trace("Retrieving student with ID: {}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return new Student(resultSet.getInt(STUDENT_ID), resultSet.getString(FIRST_NAME),
						resultSet.getString(LAST_NAME));
			}
		} catch (SQLException e) {
			logger.error("Error retrieving student", e);
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Cannot close ResultSet", e);
			}
		}
		// Return an empty Student if not found
		logger.trace("No student found with ID: {}", id);
		return new Student(id, "", "");
	}

	public List<Student> findByNameCriteria(String criteria) throws DAOException {
		List<Student> students = new ArrayList<>();
		String sql = "SELECT student_id, first_name, last_name FROM students WHERE first_name LIKE ? OR last_name LIKE ?";
		ResultSet resultSet = null;

		logger.trace("Retrieving students with criteria: {}", criteria);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, "%" + criteria + "%");
			statement.setString(2, "%" + criteria + "%");
			resultSet = statement.executeQuery();
			while (resultSet.next()) {
				students.add(new Student(resultSet.getInt(STUDENT_ID), resultSet.getString(FIRST_NAME),
						resultSet.getString(LAST_NAME)));
			}
		} catch (SQLException e) {
			logger.error("Error searching students by name", e);
			throw new DAOException();
		}finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Cannot close ResultSet", e);
			}
		}
		return students; // Returns an empty list if no student found
	}

	public Student update(int id, String firstName, String lastName) throws DAOException {
		String sql = "UPDATE students SET first_name = ?, last_name = ? WHERE student_id = ?";

		logger.trace("Updating student: {} {}", firstName, lastName);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, firstName);
			statement.setString(2, lastName);
			statement.setInt(3, id);
			statement.executeUpdate();
			return new Student(id, firstName, lastName); // Returns the updated student
		} catch (SQLException e) {
			logger.error("Error updating student", e);
			throw new DAOException();
		}
	}

	public void delete(int id) throws DAOException {
		String sql = "DELETE FROM students WHERE student_id = ?";

		logger.trace("Deleting student with ID: {}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.error("Error deleting student", e);
			throw new DAOException();
		}
	}

	public void assignToGroup(int id, int groupId) throws DAOException {
		String sql = "UPDATE students SET group_id = ? WHERE student_id = ?";

		logger.trace("Assigning student ID: {} to group ID: {}", id, groupId);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setInt(1, groupId);
			statement.setInt(2, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.error("Error assigning student to group", e);
			throw new DAOException();
		}
	}

	public List<Student> findStudentsByCourseName(String courseName) throws DAOException {

		List<Student> students = new ArrayList<>();
		ResultSet resultSet = null;

		String sql = "SELECT s.student_id, s.first_name, s.last_name "
		           + "FROM students s "
		           + "JOIN students_courses sc ON s.student_id = sc.student_id "
		           + "JOIN courses c ON sc.course_id = c.course_id "
		           + "WHERE c.course_name = ?";

		logger.trace("Retrieving students for course: {}", courseName);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, courseName);
			resultSet = statement.executeQuery();
			while (resultSet.next()) {
				students.add(new Student(resultSet.getInt(STUDENT_ID), resultSet.getString(FIRST_NAME),
						resultSet.getString(LAST_NAME)));
			}
		}catch (SQLException e) {
			logger.error("Error retrieving students by course name", e);
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Cannot close ResultSet", e);
			}
		}
		return students; // Returns an empty list if no students found
	}

}
