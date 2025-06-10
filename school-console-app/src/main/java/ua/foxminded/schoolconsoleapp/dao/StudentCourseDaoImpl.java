package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.domain.Course;
import ua.foxminded.schoolconsoleapp.domain.Student;

public class StudentCourseDaoImpl implements StudentCourseDao {

	private static Logger logger = LoggerFactory.getLogger(StudentCourseDaoImpl.class);

	public void assignToCourse(Student student, Course course) throws DAOException {

		String sql = "INSERT INTO students_courses (student_id, course_id) VALUES (?, ?) ON CONFLICT DO NOTHING";

		logger.trace("Assigning student with ID {} to course with ID {}", student.getId(), course.getId());
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, student.getId());
			statement.setInt(2, course.getId());
			statement.executeUpdate();

		} catch (SQLException e) {
			logger.error("Error assigning student to course", e);
			throw new DAOException();
		}
	}
}