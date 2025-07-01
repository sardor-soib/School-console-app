package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.service.Group;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcGroupDao implements GroupDao {

    private static final String CREATE = "insert into groups (group_name) values (?) returning *";
    private static final String FIND_BY_ID = "select * from groups where group_id = ?";
    private static final String FIND_BY_NAME = "select * from groups where group_name = ?";
    private static final String FIND_ALL = "select group_id, group_name from groups";
    private static final String FIND_BY_STUDENT_COUNT = "select g.* from groups g left join students s on g.group_id = s.group_id group by g.group_id having count(s.student_id) <= ?";
    private static final String UPDATE = "update groups set group_name = ? where group_id = ? returning *";
    private static final String DELETE = "delete from groups where group_id = ?";
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Group> groupRowMapper = new GroupRowMapper();

    public JdbcGroupDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Group create(String name) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(CREATE, groupRowMapper, name);
        } catch (Exception e) {
            throw new DAOException(String.format("Error creating group with name: %s", name), e);
        }
    }

    @Override
    public Optional<Group> getByID(int id) throws DAOException {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_BY_ID, groupRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving group with id: %d", id), e);
        }
    }

    @Override
    public Optional<List<Group>> findByName(String name) throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(FIND_BY_NAME, groupRowMapper, name));
        } catch (EmptyResultDataAccessException e) {
            throw new DAOException(String.format("Error finding groups by name: %s", name), e);
        }
    }

    @Override
    public Optional<List<Group>> getAll() throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(FIND_ALL, groupRowMapper));
        } catch (Exception e) {
            throw new DAOException("Error retrieving all groups", e);
        }
    }

    @Override
    public Group update(int id, String name) throws DAOException {
        try {
            return jdbcTemplate.queryForObject(UPDATE, groupRowMapper, name, id);
        } catch (DataAccessException e) {
            throw new DAOException(String.format("Error updating group with ID: %d", id), e);
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        try {
            jdbcTemplate.update(DELETE, id);
        } catch (DataAccessException e) {
            throw new DAOException(String.format("Error deleting group with ID: %d", id), e);
        }
    }

    @Override
    public Optional<List<Group>> findGroupsByStudentCount(int count) throws DAOException {
        try {
            return Optional.of(jdbcTemplate.query(FIND_BY_STUDENT_COUNT, groupRowMapper, count));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (DataAccessException e) {
            throw new DAOException(String.format("Error finding groups by student count: %d", count), e);
        }
    }
}
