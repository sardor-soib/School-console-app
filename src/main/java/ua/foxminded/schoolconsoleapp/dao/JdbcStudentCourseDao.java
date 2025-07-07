package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class JdbcStudentCourseDao implements StudentCourseDao {

    private static final String IS_ASSIGNED_TO_COURSE = "SELECT student_id, course_id FROM students_courses WHERE student_id = ? AND course_id = ?";
    private static final String ASSIGN_TO_COURSE = "INSERT INTO students_courses (student_id, course_id) VALUES (?, ?) ON CONFLICT DO NOTHING";
    private static final String REMOVE_FROM_COURSE = "DELETE FROM students_courses WHERE student_id = ? AND course_id = ?";
    private final JdbcTemplate jdbcTemplate;

    public JdbcStudentCourseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean isAssignedToCourse(int studentId, int courseId) throws DAOException {
        try {
            Boolean exists = jdbcTemplate.queryForObject(IS_ASSIGNED_TO_COURSE, Boolean.class, studentId, courseId);
            return Boolean.TRUE.equals(exists);
        } catch (Exception e) {
            throw new DAOException(String.format("Error checking if assignment exists for studentID: %d, courseId: %d", studentId, courseId), e);
        }
    }

    @Override
    public void assignToCourse(int studentId, int courseId) throws DAOException {
        try {
            jdbcTemplate.update(ASSIGN_TO_COURSE, studentId, courseId);
        } catch (Exception e) {
            throw new DAOException(String.format("Error assigning student: %d to course %d", studentId, courseId), e);
        }
    }

    @Override
    public void removeFromCourse(int studentId, int courseId) throws DAOException {
        try {
            jdbcTemplate.update(REMOVE_FROM_COURSE, studentId, courseId);
        } catch (Exception e) {
            throw new DAOException(String.format("Error removing student: %d from course: %d", studentId, courseId), e);
        }
    }
}
