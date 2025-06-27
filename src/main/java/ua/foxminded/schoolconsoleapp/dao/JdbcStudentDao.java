package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ua.foxminded.schoolconsoleapp.service.Student;

@Repository
public class JdbcStudentDao implements StudentDao {

	private final JdbcTemplate jdbcTemplate;
	private final RowMapper<Student> studentRowMapper = new StudentRowMapper();
	private static final String FIND_BY_NAME = "select * from students where first_name = ? or last_name = ?";
	private static final String FIND_BY_COURSE_NAME = "select s.* from students s join students_courses sc on s.student_id = sc.student_id "
			+ "join courses c on sc.course_id = c.course_id where c.course_name = ?";
	
	public JdbcStudentDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Student create(String firstName, String lastName) throws DAOException {
		try {
			return jdbcTemplate.queryForObject("INSERT INTO students (first_name, last_name) VALUES (?, ?) RETURNING *",
					studentRowMapper, firstName, lastName);
		} catch (Exception e) {
			throw new DAOException("Error creating student", e);
		}
	}

	@Override
	public Optional<Student> getByID(int id) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.queryForObject("SELECT * FROM students WHERE student_id = ?", studentRowMapper, id));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (Exception e) {
			throw new DAOException("Error retrieving student with ID: " + id, e);
		}
	}

	@Override
	public Optional<List<Student>> findByName(String firstName, String lastName) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.query(FIND_BY_NAME, studentRowMapper, firstName, lastName));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (Exception e) {
			throw new DAOException("Error finding students by name: " + firstName + " " + lastName, e);
		}
	}

	@Override
	public Optional<List<Student>> findByCourseName(String courseName) throws DAOException {
		try {
			List<Student> students = jdbcTemplate.query(FIND_BY_COURSE_NAME, studentRowMapper, courseName);
			return students.isEmpty() ? Optional.empty() : Optional.of(students);
		} catch (Exception e) {
			throw new DAOException("Error finding students by course name: " + courseName, e);
		}
	}
	
	@Override
	public Optional<List<Student>> getAll() throws DAOException {
		try {
			List<Student> students = jdbcTemplate.query("SELECT * FROM students", studentRowMapper);
			return students.isEmpty() ? Optional.empty() : Optional.of(students);
		} catch (Exception e) {
			throw new DAOException("Error retrieving all students", e);
		}
	}

	@Override
	public Student update(int id, String firstName, String lastName) throws DAOException {
		try {
			return jdbcTemplate.queryForObject(
					"UPDATE students SET first_name = ?, last_name = ? WHERE student_id = ? RETURNING *",
					studentRowMapper, firstName, lastName, id);
		} catch (Exception e) {
			throw new DAOException("Error updating student with ID: " + id, e);
		}
	}

	@Override
	public void assignToGroup(int studentId, int groupId) throws DAOException {
		try {
			jdbcTemplate.update("UPDATE students SET group_id = ? WHERE student_id = ?", groupId, studentId);
		} catch (Exception e) {
			throw new DAOException("Error assigning student with ID: " + studentId + " to group with ID: " + groupId,
					e);
		}
	}

	@Override
	public void delete(int id) throws DAOException {
		try {
			jdbcTemplate.update("DELETE FROM students WHERE student_id = ?", id);
		} catch (Exception e) {
			throw new DAOException("Error deleting student with ID: " + id, e);
		}
	}

}
