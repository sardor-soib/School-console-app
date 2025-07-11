package ua.foxminded.schoolconsoleapp.dao.jdbc;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.CourseDao;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.mapper.CourseRowMapper;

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
    private final RowMapper<CourseEntity> courseRowMapper = new CourseRowMapper();

    public JdbcCourseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public CourseEntity create(CourseEntity course) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(CREATE, courseRowMapper, course.getName(), course.getDescription());
        } catch (Exception e) {
            throw new DAOException(String.format("Error creating course with name: %s", course.getName()), e);
        }
    }

    @Override
    public Optional<CourseEntity> getByID(int id) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(GET_BY_ID, courseRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving course with ID: %d", id), e);
        }
    }

    @Override
    public Optional<CourseEntity> findByName(String name) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_BY_NAME, courseRowMapper, name));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving course with name: %s", name), e);
        }
    }

    @Override
    public Optional<List<CourseEntity>> getAll() throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(GET_ALL, courseRowMapper));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException("Error retrieving all courses", e);
        }
    }

    @Override
    public CourseEntity update(CourseEntity course) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(UPDATE, courseRowMapper, course.getName(), course.getDescription(), course.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating course with ID: %d", course.getId()), e);
        }
    }

    @Override
    public void delete(CourseEntity course) throws DAOException {
        try {
            jdbcTemplate.update(DELETE, course.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error deleting course with ID: %d", course.getId()), e);
        }
    }
}
