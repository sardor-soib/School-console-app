package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StudentCourseDaoImpl implements StudentCourseDao {

	private static Logger logger = LoggerFactory.getLogger(StudentCourseDaoImpl.class);
	
	public boolean isAssignedToCourse(int studentId, int courseId) throws DAOException {

		String sql = "SELECT student_id, course_id FROM students_courses WHERE student_id = ? AND course_id = ?";

		logger.trace("Checking if student with ID {} is assigned to course with ID {}", studentId, courseId);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, studentId);
			statement.setInt(2, courseId);
			return statement.executeQuery().next();

		} catch (SQLException e) {
			logger.error("Error checking student assignment to course", e);
			throw new DAOException();
		}
	}

	public void assignToCourse(int studentId, int courseId) throws DAOException {

		String sql = "INSERT INTO students_courses (student_id, course_id) VALUES (?, ?) ON CONFLICT DO NOTHING";

		logger.trace("Assigning student with ID {} to course with ID {}", studentId, courseId);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, studentId);
			statement.setInt(2, courseId);
			statement.executeUpdate();

		} catch (SQLException e) {
			logger.error("Error assigning student to course", e);
			throw new DAOException();
		}
	}
	
	public void removeFromCourse(int studentId, int courseId) throws DAOException {

		String sql = "DELETE FROM students_courses WHERE student_id = ? AND course_id = ?";

		logger.trace("Removing student with ID {} from course with ID {}", studentId, courseId);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, studentId);
			statement.setInt(2, courseId);
			statement.executeUpdate();

		} catch (SQLException e) {
			logger.error("Error removing student from course", e);
			throw new DAOException();
		}
	}
}