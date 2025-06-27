package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import ua.foxminded.schoolconsoleapp.service.Group;

@Repository
public class JdbcGroupDao implements GroupDao {

	private final JdbcTemplate jdbcTemplate;
	private final RowMapper<Group> groupRowMapper = new GroupRowMapper();
	public static final String FIND_BY_NAME = "select * from groups where group_name = ?";
	public static final String FIND_BY_ID = "select * from groups where group_id = ?";
	public static final String FIND_ALL = "select group_id, group_name from groups";
	public static final String FIND_BY_STUDENT_COUNT = "select g.* from groups g "
			+ "left join students s on g.group_id = s.group_id " + "group by g.group_id having count(s.student_id) <= ?";
	

	public JdbcGroupDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Group create(String name) throws DAOException {
		try {
			return jdbcTemplate.queryForObject("INSERT INTO groups (group_name) VALUES (?) RETURNING *", groupRowMapper,
					name);
		} catch (Exception e) {
			throw new DAOException("Error creating group with name: " + name, e);
		}
	}

	@Override
	public Optional<Group> getByID(int id) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.queryForObject(FIND_BY_ID, groupRowMapper, id));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (Exception e) {
			throw new DAOException("Error retrieving group with id: " + id, e);
		}
	}

	@Override
	public Optional<List<Group>> findByName(String name) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.query(FIND_BY_NAME, groupRowMapper, name));
		} catch (EmptyResultDataAccessException e) {
			throw new DAOException("Error finding groups by name: " + name, e);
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
			return jdbcTemplate.queryForObject("UPDATE groups SET group_name = ? WHERE group_id = ? RETURNING *",
					groupRowMapper, name, id);
		} catch (DataAccessException e) {
			throw new DAOException("Error updating group with ID: " + id, e);
		}
	}

	@Override
	public void delete(int id) throws DAOException {
		try {
			jdbcTemplate.update("DELETE FROM groups WHERE group_id = ?", id);
		} catch (DataAccessException e) {
			throw new DAOException("Error deleting group with ID: " + id, e);
		}
	}

	@Override
	public Optional<List<Group>> findGroupsByStudentCount(int count) throws DAOException {
		try {
			return Optional.of(jdbcTemplate.query(FIND_BY_STUDENT_COUNT, groupRowMapper, count));
		} catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		} catch (DataAccessException e) {
			throw new DAOException("Error finding groups by student count: " + count, e);
		}
	}
}
