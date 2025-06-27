package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class JdbcStudentCourseDao implements StudentCourseDao {

	private final JdbcTemplate jdbcTemplate;
	public static final String IS_ASSIGNED_TO_COURSE = "SELECT student_id, course_id FROM students_courses WHERE student_id = ? AND course_id = ?";
	public static final String ASSIGN_TO_COURSE = "INSERT INTO students_courses (student_id, course_id) VALUES (?, ?) ON CONFLICT DO NOTHING";
	public static final String REMOVE_FROM_COURSE = "DELETE FROM students_courses WHERE student_id = ? AND course_id = ?";
	
	public JdbcStudentCourseDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public boolean isAssignedToCourse(int studentId, int courseId) throws DAOException {
	    try {
	        Boolean exists = jdbcTemplate.queryForObject(
	            "SELECT EXISTS (SELECT 1 FROM students_courses WHERE student_id = ? AND course_id = ?)",
	            Boolean.class,
	            studentId, courseId
	        );
	        return Boolean.TRUE.equals(exists);
	    } catch (Exception e) {
	        throw new DAOException("Error checking if assignment exists", e);
	    }
	}


	@Override
	public void assignToCourse(int studentId, int courseId) throws DAOException {
		try {
			jdbcTemplate.update(ASSIGN_TO_COURSE, studentId, courseId);
		} catch (Exception e) {
			throw new DAOException("Error assigning student to course", e);
		}
	}

	@Override
	public void removeFromCourse(int studentId, int courseId) throws DAOException {
		try {
			jdbcTemplate.update(REMOVE_FROM_COURSE, studentId, courseId);
		} catch (Exception e) {
			throw new DAOException("Error removing student from course", e);
		}
	}

}
