package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.domain.Student;

public class StudentDaoImpl implements StudentDao {

	static final Logger logger = Logger.getLogger(StudentDaoImpl.class.getName());

	public Student create(String firstName, String lastName) throws DAOException {

		String sql = "insert into students (first_name, last_name) values (?, ?);";
		ResultSet resultSet = null;
		Student student = null;

		logger.log(Level.INFO, "Creating student: {0}", firstName + " " + lastName);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, firstName);
			statement.setString(2, lastName);
			statement.execute();
			resultSet = statement.getGeneratedKeys();
			resultSet.next();
			student = new Student(resultSet.getInt("student_id"), resultSet.getString("first_Name"), resultSet.getString("last_Name"));
			logger.log(Level.INFO, "Student created with ID: {0}", student.getId());
		} catch (SQLException e) {
			logger.severe("Error creating student: " + e.getMessage());
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.severe("Cannot close ResultSet: " + e.getMessage());
			}
		}
		return student; // Returns the created student with ID
	}

	public Student getByID(int id) throws DAOException {
		String sql = "SELECT student_id, student_name FROM students WHERE student_id = ?";
		ResultSet resultSet = null;

		logger.log(Level.INFO, "Retrieving student with ID: {0}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return new Student(resultSet.getInt("id"), resultSet.getString("firstName"), resultSet.getString("lastName"));
			}
		} catch (SQLException e) {
			logger.severe("Error retrieving student: " + e.getMessage());
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.severe("Error closing ResultSet: " + e.getMessage());
			}
		}
		// Return an empty Student if not found
		logger.log(Level.INFO, "No student found with ID: {0}", id);
		return new Student(id, "", "");
	}

	public List<Student> findByNameCriteria(String criteria) throws DAOException {
		List<Student> students = new ArrayList<>();
		String sql = "SELECT student_id, student_name FROM students WHERE first_name LIKE %?% OR last_name LIKE %?%";

		logger.log(Level.INFO, "Retrieving students with name: {0}", criteria);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, criteria);
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
				students.add(new Student(resultSet.getInt("student_id"), resultSet.getString("first_Name"), resultSet.getString("last_Name")));
			}
		} catch (SQLException e) {
			logger.severe("Error searching students by name: " + e.getMessage());
			throw new DAOException();
		}
		return students; // Returns an empty list if no student found
	}

	public Student update(int id, String firstName, String lastName) throws DAOException {
		String sql = "UPDATE students SET first_name = ? last_name = ? WHERE student_id = ?";

		logger.log(Level.INFO, "Updating student: {0}", firstName + " " + lastName);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, firstName);
			statement.setString(2, lastName);
			statement.setInt(3, id);
			statement.executeUpdate();
			ResultSet resultSet = statement.getGeneratedKeys();
			resultSet.next();
			return new Student(resultSet.getInt("student_id"), resultSet.getString("first_Name"), resultSet.getString("last_Name"));
		} catch (SQLException e) {
			logger.log(Level.SEVERE, "Error updating student: " + e.getMessage());
			throw new DAOException();
		}
	}
	
	public void assignToGroup(int id, int groupId) throws DAOException {
		String sql = "UPDATE students SET group_id = ? WHERE student_id = ?";

		logger.log(Level.INFO, "Updating student with id: {0}", String.valueOf(id));
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setInt(1, groupId);
			statement.setInt(2, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.log(Level.SEVERE, "Error updating student: " + e.getMessage());
			throw new DAOException();
		}
	}

	public void delete(int id) throws DAOException {
		String sql = "DELETE FROM students WHERE student_id = ?";

		logger.log(Level.INFO, "Deleting student: {0}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.log(Level.SEVERE, "Error deleting student: " + e.getMessage());
			throw new DAOException();
		}
	}
	
}
