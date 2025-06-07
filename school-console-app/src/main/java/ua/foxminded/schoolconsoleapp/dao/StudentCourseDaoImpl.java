package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.domain.Course;
import ua.foxminded.schoolconsoleapp.domain.Student;

public class StudentCourseDaoImpl implements StudentCourseDao {

	Logger logger = Logger.getLogger(StudentCourseDaoImpl.class.getName());

	public void assignCourseToStudent(Student student, Course course) throws DAOException {

		String sql = "INSERT INTO student_courses (student_id, course_id) VALUES (?, ?) ON CONFLICT DO NOTHING";

		logger.info("Assigning student ID: " + student.getId() + " to course ID: " + course.getId());
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, student.getId());
			statement.setInt(2, course.getId());
			statement.executeUpdate();

		} catch (SQLException e) {
			logger.log(Level.SEVERE, "Error assigning student to course: " + e.getMessage());
			throw new DAOException();
		}
	}
}