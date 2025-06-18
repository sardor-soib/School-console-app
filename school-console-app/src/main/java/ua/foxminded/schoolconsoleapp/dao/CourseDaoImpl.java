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

import ua.foxminded.schoolconsoleapp.domain.Course;

public class CourseDaoImpl implements CourseDao {

	private static Logger logger = LoggerFactory.getLogger(CourseDaoImpl.class);
	
	private static final String COURSE_ID = "course_id";
	private static final String COURSE_NAME = "course_name";
	private static final String COURSE_DESCRIPTION = "course_description";

	public Course create(String name, String description) throws DAOException {
		String sql = "INSERT INTO courses (course_name, course_description) VALUES (?, ?)";
		ResultSet resultSet = null;
		Course course = null;

		logger.trace("Creating course with name: {}, description: {}", name, description);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			statement.setString(1, name);
			statement.setString(2, description);
			statement.executeUpdate();
			resultSet = statement.getGeneratedKeys();
			resultSet.next();
			course = new Course(resultSet.getInt(COURSE_ID), resultSet.getString(COURSE_NAME),
					resultSet.getString(COURSE_DESCRIPTION));
		} catch (SQLException e) {
			logger.error("Error creating course", e);
			throw new DAOException();
		}finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Error closing ResultSet", e);
			}
		}
		return course; // Returns the created course with ID
	}

	public Course getByID(int id) throws DAOException {
		String sql = "SELECT course_id, course_name, course_description FROM courses WHERE course_id = ?";
		ResultSet resultSet = null;
		logger.trace("Retrieving course with ID: {}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return new Course(resultSet.getInt(COURSE_ID), resultSet.getString(COURSE_NAME),
						resultSet.getString(COURSE_DESCRIPTION));
			}
		} catch (SQLException e) {
			logger.error("Error retrieving course by ID", e);
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Error closing ResultSet", e);
			}
		}
		logger.trace("No course found with ID: {}", id);
		return new Course(0, "", ""); // Return an empty course if not found
	}

	public List<Course> findByNameCriteria(String criteria) throws DAOException {
		List<Course> courses = new ArrayList<>();
		String sql = "SELECT course_id, course_name, course_description FROM courses WHERE course_name LIKE ?";
		ResultSet resultSet = null;
		
		logger.trace("Searching courses by name with criteria: {}", criteria);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, "%" + criteria + "%");
			resultSet = statement.executeQuery();
			while (resultSet.next()) {
				courses.add(new Course(resultSet.getInt(COURSE_ID), resultSet.getString(COURSE_NAME),
						resultSet.getString(COURSE_DESCRIPTION)));
			}
		} catch (SQLException e) {
			logger.error("Error searching courses by name", e);
			throw new DAOException();
		}finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Error closing ResultSet", e);
			}
		}
		return courses;
	}

	public Course update(int id, String name, String description) throws DAOException {
		String sql = "UPDATE courses SET course_name = ?, course_description = ? WHERE course_id = ?";
		logger.trace("Updating course with ID: {}, name: {}, description: {}", id, name, description);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, name);
			statement.setString(2, description);
			statement.setInt(3, id);
			return new Course(id, name, description);
		} catch (SQLException e) {
			logger.error("Error updating course", e);
			throw new DAOException();
		}
	}

	public void delete(int id) throws DAOException {
		String sql = "DELETE FROM courses WHERE course_id = ?";
		logger.trace("Deleting course with ID: {}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.error("Error deleting course with ID", e);
			throw new DAOException();
		}
	}
}
