package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ua.foxminded.schoolconsoleapp.service.Course;

@Qualifier("courses")
@Repository
public class JdbcCourseDao implements CourseDao {

	private final JdbcTemplate jdbcTemplate;
	private final RowMapper<Course> courseRowMapper = new CourseRowMapper();
	public static final String FIND_BY_NAME = "select * from courses where course_name = ?";

	public JdbcCourseDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Course create(String name, String description) throws DAOException {
		try {
			return jdbcTemplate.queryForObject(
					"INSERT INTO courses (course_name, course_description) VALUES (?, ?) RETURNING *", courseRowMapper,
					name, description);
		} catch (Exception e) {
			throw new DAOException("Error creating course", e);
		}
	}

	@Override
	public Optional<Course> getByID(int id) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.queryForObject("SELECT * FROM courses WHERE course_id = ?", courseRowMapper, id));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (Exception e) {
			throw new DAOException("Error retrieving course with ID: " + id, e);
		}
	}

	@Override
	public Optional<Course> findByName(String name) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.queryForObject(FIND_BY_NAME, courseRowMapper, name));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (Exception e) {
			throw new DAOException("Error retrieving course with name: " + name, e);
		}
	}
	
	@Override
	public Optional<List<Course>> getAll() throws DAOException {
		try {
			return Optional.of(jdbcTemplate.query("SELECT * FROM courses", courseRowMapper));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (Exception e) {
			throw new DAOException("Error retrieving all courses", e);
		}
	}

	@Override
	public Course update(int id, String name, String description) throws DAOException {
		try {
			return jdbcTemplate.queryForObject(
					"UPDATE courses SET course_name = ?, course_description = ? WHERE course_id = ? RETURNING *",
					courseRowMapper, name, description, id);
		} catch (Exception e) {
			throw new DAOException("Error updating course with ID: " + id, e);
		}
	}

	@Override
	public void delete(int id) throws DAOException {
		try {
			jdbcTemplate.update("DELETE FROM courses WHERE course_id = ?", id);
		} catch (Exception e) {
			throw new DAOException("Error deleting course with ID: " + id, e);
		}
	}
}
