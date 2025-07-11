package ua.foxminded.schoolconsoleapp.dao.jdbc;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.mapper.StudentRowMapper;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcStudentDao implements StudentDao {

    private static final String CREATE = "insert into students (first_name, last_name) values (?, ?) returning *";
    private static final String FIND_BY_ID = "select * from students where student_id = ?";
    private static final String FIND_BY_NAME = "select * from students where first_name = ? or last_name = ?";
    private static final String FIND_BY_COURSE_NAME = "select s.* from students s join students_courses sc on s.student_id = sc.student_id " + "join courses c on sc.course_id = c.course_id where c.course_name = ?";
    private static final String FIND_ALL = "select * from students";
    private static final String UPDATE = "update students set first_name = ?, last_name = ? where student_id = ? returning *";
    private static final String DELETE = "delete from students where student_id = ?";
    private static final String ASSIGN_TO_GROUP = "update students set group_id = ? where student_id = ?";
    private static final String IS_ASSIGNED_TO_GROUP = "select count(*) from students where student_id = ? and group_id = ?";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<StudentEntity> studentRowMapper = new StudentRowMapper();

    public JdbcStudentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public StudentEntity create(StudentEntity student) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(CREATE, studentRowMapper, student.getFirstName(), student.getLastName());
        } catch (Exception e) {
            throw new DAOException(String.format(
                    "Error creating student with name: %s %s", student.getFirstName(), student.getLastName()), e);
        }
    }

    @Override
    public Optional<StudentEntity> getByID(int id) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_BY_ID, studentRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving student with ID: %d", id), e);
        }
    }

    @Override
    public Optional<List<StudentEntity>> findByName(String firstName, String lastName) throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(FIND_BY_NAME, studentRowMapper, firstName, lastName));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding students by name: %s %s", firstName, lastName), e);
        }
    }

    @Override
    public Optional<List<StudentEntity>> findByCourseName(String courseName) throws DAOException {
        try {
            List<StudentEntity> students = jdbcTemplate.query(FIND_BY_COURSE_NAME, studentRowMapper, courseName);
            return students.isEmpty() ? Optional.empty() : Optional.of(students);
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding students by course name %s: ", courseName), e);
        }
    }

    @Override
    public Optional<List<StudentEntity>> getAll() throws DAOException {
        try {
            List<StudentEntity> students = jdbcTemplate.query(FIND_ALL, studentRowMapper);
            return students.isEmpty() ? Optional.empty() : Optional.of(students);
        } catch (Exception e) {
            throw new DAOException("Error retrieving all students", e);
        }
    }

    @Override
    public StudentEntity update(StudentEntity student) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(UPDATE, studentRowMapper, student.getFirstName(), student.getLastName(), student.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating student with ID: %d", student.getId()), e);
        }
    }

    @Override
    public void assignToGroup(StudentEntity student, GroupEntity group) throws DAOException {
        try {
            jdbcTemplate.update(ASSIGN_TO_GROUP, group.getId(), student.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error assigning student: %d to group: %d", student.getId(), group.getId()), e);
        }
    }

    public boolean isAssignedToGroup(StudentEntity student, GroupEntity group) throws DAOException {
        try {
            Integer count = jdbcTemplate.queryForObject(IS_ASSIGNED_TO_GROUP, Integer.class, student.getId(), group.getId());
            return count != null && count > 0;
        } catch (Exception e) {
            throw new DAOException(String.format("Error checking if assignment exists for studentID: %d, groupID: %d", student.getId(), group.getId()), e);
        }
    }

    @Override
    public void delete(StudentEntity student) throws DAOException {
        try {
            jdbcTemplate.update(DELETE, student.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error deleting student with ID: %d", student.getId()), e);
        }
    }
}
