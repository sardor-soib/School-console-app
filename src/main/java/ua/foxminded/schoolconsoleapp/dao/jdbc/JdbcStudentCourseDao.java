package ua.foxminded.schoolconsoleapp.dao.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;

@Repository
public class JdbcStudentCourseDao implements StudentCourseDao {

    private static final String IS_ASSIGNED_TO_COURSE = "select count(*) from students_courses where student_id = ? and course_id = ?";
    private static final String ASSIGN_TO_COURSE = "insert into students_courses (student_id, course_id) values (?, ?) on conflict do nothing";
    private static final String REMOVE_FROM_COURSE = "delete from students_courses where student_id = ? and course_id = ?";
    private final JdbcTemplate jdbcTemplate;

    public JdbcStudentCourseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean isAssignedToCourse(StudentEntity student, CourseEntity course) throws DAOException {
        try {
            Integer count = jdbcTemplate.queryForObject(IS_ASSIGNED_TO_COURSE, Integer.class, student.getId(), course.getId());
            return count != null && count > 0;
        } catch (Exception e) {
            throw new DAOException(String.format("Error checking if assignment exists for studentID: %d, courseId: %d", student.getId(), course.getId()), e);
        }
    }

    @Override
    public void assignToCourse(StudentEntity student, CourseEntity course) throws DAOException {
        try {
            jdbcTemplate.update(ASSIGN_TO_COURSE, student.getId(), course.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error assigning student: %d to course %d", student.getId(), course.getId()), e);
        }
    }

    @Override
    public void removeFromCourse(StudentEntity student, CourseEntity course) throws DAOException {
        try {
            jdbcTemplate.update(REMOVE_FROM_COURSE, student.getId(), course.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error removing student: %d from course: %d", student.getId(), course.getId()), e);
        }
    }
}
