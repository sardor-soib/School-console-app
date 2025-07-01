package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.service.Student;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcStudentDao implements StudentDao {

    private static final String CREATE = "INSERT INTO students (first_name, last_name) VALUES (?, ?) RETURNING *";
    private static final String FIND_BY_ID = "select * from students where student_id = ?";
    private static final String FIND_BY_NAME = "select * from students where first_name = ? or last_name = ?";
    private static final String FIND_BY_COURSE_NAME = "select s.* from students s join students_courses sc on s.student_id = sc.student_id " + "join courses c on sc.course_id = c.course_id where c.course_name = ?";
    private static final String FIND_ALL = "select * from students";
    private static final String UPDATE = "UPDATE students SET first_name = ?, last_name = ? WHERE student_id = ? RETURNING *";
    private static final String DELETE = "DELETE FROM students WHERE student_id = ?";
    private static final String ASSIGN_TO_GROUP = "INSERT INTO students_groups (student_id, group_id) VALUES (?, ?) ON CONFLICT DO NOTHING";
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Student> studentRowMapper = new StudentRowMapper();

    public JdbcStudentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Student create(String firstName, String lastName) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(CREATE, studentRowMapper, firstName, lastName);
        } catch (Exception e) {
            throw new DAOException(String.format("Error creating student with name: %s %s", firstName, lastName), e);
        }
    }

    @Override
    public Optional<Student> getByID(int id) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_BY_ID, studentRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving student with ID: %d", id), e);
        }
    }

    @Override
    public Optional<List<Student>> findByName(String firstName, String lastName) throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(FIND_BY_NAME, studentRowMapper, firstName, lastName));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding students by name: %s %s", firstName, lastName), e);
        }
    }

    @Override
    public Optional<List<Student>> findByCourseName(String courseName) throws DAOException {
        try {
            List<Student> students = jdbcTemplate.query(FIND_BY_COURSE_NAME, studentRowMapper, courseName);
            return students.isEmpty() ? Optional.empty() : Optional.of(students);
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding students by course name %s: ", courseName), e);
        }
    }

    @Override
    public Optional<List<Student>> getAll() throws DAOException {
        try {
            List<Student> students = jdbcTemplate.query(FIND_ALL, studentRowMapper);
            return students.isEmpty() ? Optional.empty() : Optional.of(students);
        } catch (Exception e) {
            throw new DAOException("Error retrieving all students", e);
        }
    }

    @Override
    public Student update(int id, String firstName, String lastName) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(UPDATE, studentRowMapper, firstName, lastName, id);
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating student with ID: %d", id), e);
        }
    }

    @Override
    public void assignToGroup(int studentId, int groupId) throws DAOException {
        try {
            jdbcTemplate.update(ASSIGN_TO_GROUP, groupId, studentId);
        } catch (Exception e) {
            throw new DAOException(String.format("Error assigning student: %d to group: %d", studentId, groupId), e);
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        try {
            jdbcTemplate.update(DELETE, id);
        } catch (Exception e) {
            throw new DAOException(String.format("Error deleting student with ID: %d", id), e);
        }
    }
}
