package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.service.Course;

import java.util.List;
import java.util.Optional;

@Qualifier("courses")
@Repository
public class JdbcCourseDao implements CourseDao {

    private static final String CREATE = "insert into courses (course_name, course_description) values (?, ?) returning *";
    private static final String FIND_BY_NAME = "select * from courses where course_name = ?";
    private static final String GET_BY_ID = "select * from courses where course_id = ?";
    private static final String GET_ALL = "select * from courses";
    private static final String UPDATE = "update courses set course_name = ?, course_description = ? where course_id = ? returning *";
    private static final String DELETE = "delete from courses where course_id = ?";
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Course> courseRowMapper = new CourseRowMapper();

    public JdbcCourseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Course create(String name, String description) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(CREATE, courseRowMapper, name, description);
        } catch (Exception e) {
            throw new DAOException(String.format("Error creating course with name: %s", name), e);
        }
    }

    @Override
    public Optional<Course> getByID(int id) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(GET_BY_ID, courseRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving course with ID: %d", id), e);
        }
    }

    @Override
    public Optional<Course> findByName(String name) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_BY_NAME, courseRowMapper, name));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving course with name: %s", name), e);
        }
    }

    @Override
    public Optional<List<Course>> getAll() throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(GET_ALL, courseRowMapper));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException("Error retrieving all courses", e);
        }
    }

    @Override
    public Course update(int id, String name, String description) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(UPDATE, courseRowMapper, name, description, id);
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating course with ID: %d", id), e);
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        try {
            jdbcTemplate.update(DELETE, id);
        } catch (Exception e) {
            throw new DAOException(String.format("Error deleting course with ID: %d", id), e);
        }
    }
}
