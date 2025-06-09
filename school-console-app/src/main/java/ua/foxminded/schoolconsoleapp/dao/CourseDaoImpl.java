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

import ua.foxminded.schoolconsoleapp.domain.Course;

public class CourseDaoImpl {

	static final Logger logger = Logger.getLogger(CourseDaoImpl.class.getName());

	public Course create(String name, String description) throws DAOException {
		String sql = "INSERT INTO courses (course_name, course_description) VALUES (?, ?)";
		ResultSet resultSet = null;
		Course course = null;

		logger.log(Level.INFO, "Creating course: {0}", name);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			statement.setString(1, name);
			statement.setString(2, description);
			statement.executeUpdate();
			resultSet = statement.getGeneratedKeys();
			resultSet.next();
			course = new Course(resultSet.getInt("course_id"), resultSet.getString("course_name"),
					resultSet.getString("course_description"));
		} catch (SQLException e) {
			logger.severe("Error creating course: " + e.getMessage());
			throw new DAOException();
		}
		return course; // Returns the created course with ID
	}

	public Course getByID(int id) throws DAOException {
		String sql = "SELECT course_id, course_name, course_description FROM courses WHERE id = ?";
		ResultSet resultSet = null;
		logger.log(Level.INFO, "Retrieving course with ID: {0}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return new Course(resultSet.getInt("course_id"), resultSet.getString("course_name"),
						resultSet.getString("description"));
			}
		} catch (SQLException e) {
			logger.severe("Error retrieving course: " + e.getMessage());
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
		logger.log(Level.INFO, "No course found with ID: {0}", id);
		return null;
	}

	public List<Course> findByNameCriteria(String criteria) throws DAOException {
		List<Course> courses = new ArrayList<>();
		String sql = "SELECT course_id, course_name, course_description FROM courses WHERE course_name LIKE = %?%";
		logger.log(Level.INFO, "Retrieving courses for criteria: {0}", criteria);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, criteria);
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
				courses.add(new Course(resultSet.getInt("course_id"), resultSet.getString("course_name"),
						resultSet.getString("description")));
			}
		} catch (SQLException e) {
			logger.severe("Error searching courses by name: " + e.getMessage());
			throw new DAOException();
		}
		return courses;
	}

	public Course update(int id, String name, String description) throws DAOException {
		String sql = "UPDATE courses SET course_name = ?, course_description = ? WHERE course_id = ?";
		ResultSet resultSet = null;
		logger.log(Level.INFO, "Updating course: {0}", name);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, name);
			statement.setString(2, description);
			statement.setInt(3, id);
			statement.executeUpdate();
			resultSet = statement.getGeneratedKeys();
			resultSet.next();
			return new Course(resultSet.getInt("course_id"), resultSet.getString("course_name"),
					resultSet.getString("course_description"));
		} catch (SQLException e) {
			logger.severe("Error updating course: " + e.getMessage());
			throw new DAOException();
		}
	}

	public void delete(int id) throws DAOException {
		String sql = "DELETE FROM courses WHERE course_id = ?";
		logger.log(Level.INFO, "Deleting course: {0}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.severe("Error deleting course: " + e.getMessage());
			throw new DAOException();
		}
	}
}
