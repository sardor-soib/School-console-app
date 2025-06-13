package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.domain.Group;

public class GroupDaoImpl implements GroupDao {

	private static Logger logger = LoggerFactory.getLogger(GroupDaoImpl.class);
	private static final String GROUP_ID = "group_id";
	private static final String GROUP_NAME = "group_name";

	public Group create(String name) throws DAOException {
		String sql = "INSERT INTO groups (group_name) VALUES (?)";
		ResultSet resultSet = null;

		logger.trace("Creating group with name: {}", name);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, name);
			statement.executeUpdate();
			resultSet = statement.getGeneratedKeys();
			resultSet.next();
			return new Group(resultSet.getInt(GROUP_ID), resultSet.getString(GROUP_NAME));
		} catch (SQLException e) {
			logger.error("Error creating group: {}", e.getMessage());
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Error closing ResultSet", e);
			}
		}
	}

	public Group getByID(int id) throws DAOException {
		String sql = "SELECT group_id, group_name FROM groups WHERE group_id = ?";
		ResultSet resultSet = null;

		logger.trace("Retrieving group with ID: {}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return new Group(resultSet.getInt(GROUP_ID), resultSet.getString(GROUP_NAME));
			}
		} catch (SQLException e) {
			logger.error("Error retrieving group by ID", e);
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.error("Error closing ResultSet", e);
			}
		}
		logger.warn("Group with ID {} not found", id);
		return new Group(id, "");
	}

	public List<Group> findByNameCriteria(String criteria) throws DAOException {
		List<Group> groups = new ArrayList<>();
		String sql = "SELECT group_id, group_name FROM groups WHERE group_name LIKE ?";

		logger.trace("Searching groups by name criteria: {}", "%" + criteria + "%");
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, criteria);
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
				groups.add(new Group(resultSet.getInt(GROUP_ID), resultSet.getString(GROUP_NAME)));
			}
		} catch (SQLException e) {
			logger.error("Error searching groups by name criteria", e);
			throw new DAOException();
		}
		return groups;
	}

	public Group update(int id, String name) throws DAOException {
		String sql = "UPDATE groups SET group_name = ? WHERE group_id = ?";

		logger.trace("Updating group with ID: {} to name: {}", id, name);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, name);
			statement.setInt(2, id);
			statement.executeUpdate();
			return new Group(id, name);
		} catch (SQLException e) {
			logger.error("Error updating group", e);
			throw new DAOException();
		}
	}

	public void delete(int id) throws DAOException {
		String sql = "DELETE FROM groups WHERE group_id = ?";

		logger.trace("Deleting group with ID: {}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.error("Error deleting group with ID: {}", id, e);
			throw new DAOException();
		}
	}

	public Map<Group, Integer> findGroupByStudentCount(int count) throws SQLException, DAOException {

		Map<Group, Integer> groupsWithStudentCount = new HashMap<>();

		String sql = "SELECT g.group_id, g.group_name, COUNT(s.student_id) AS student_count " + 
		"FROM groups g " + 
		"LEFT JOIN students s ON g.group_id = s.group_id " + 
		"GROUP BY g.group_id, g.group_name "+ 
		"HAVING COUNT(s.student_id) <= ?;";

		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, count);
			ResultSet resultSet = statement.executeQuery();

			while (resultSet.next()) {
				int groupId = resultSet.getInt(GROUP_ID);
				String groupName = resultSet.getString(GROUP_NAME);
				int studentCount = resultSet.getInt("student_count");

				groupsWithStudentCount.put(new Group(groupId, groupName), studentCount);
			}
		} catch (SQLException e) {
			logger.error("Error retrieving groups with student count", e);
			throw new DAOException();
		}
		return groupsWithStudentCount;
	}

}
