package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.domain.Group;

public class GroupDaoImpl implements GroupDao {

	static final Logger logger = Logger.getLogger(GroupDaoImpl.class.getName());

	public Group create(String name) throws DAOException {
		String sql = "INSERT INTO groups (group_name) VALUES (?)";
		

		logger.log(Level.INFO, "Creating group: {0}", name);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, name);
			statement.executeUpdate();
			ResultSet resultSet = statement.getGeneratedKeys();
			resultSet.next();
			return new Group(resultSet.getInt("group_id"), resultSet.getString("group_name"));
		} catch (SQLException e) {
			logger.severe("Error creating group: " + e.getMessage());
			throw new DAOException();
		}
	}

	public Group getByID(int id) throws DAOException {
		String sql = "SELECT group_id, group_name FROM groups WHERE id = ?";
		ResultSet resultSet = null;

		logger.log(Level.INFO, "Retrieving group with ID: {0}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return new Group(resultSet.getInt("group_id"), resultSet.getString("group_name"));
			}
		} catch (SQLException e) {
			logger.severe("Error retrieving group: " + e.getMessage());
			throw new DAOException();
		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				logger.severe("Error closing ResultSet: " + e.getMessage());
			}
		}
		logger.log(Level.INFO, "No group found with ID: {0}", id);
		return new Group(id, "");
	}

	public List<Group> findByNameCriteria(String criteria) throws DAOException {
		List<Group> groups = new ArrayList<>();
		String sql = "SELECT group_id, group_name FROM groups WHERE group_name = %?%";

		logger.log(Level.INFO, "Retrieving groups with citeria: {0}", criteria);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, criteria);
			ResultSet resultSet = statement.executeQuery();
			while (resultSet.next()) {
				groups.add(new Group(resultSet.getInt("group_id"), resultSet.getString("group_name")));
			}
		} catch (SQLException e) {
			logger.severe("Error searching groups by name: " + e.getMessage());
			throw new DAOException();
		}
		return groups;
	}

	public Group update(int id, String name) throws DAOException {
		String sql = "UPDATE groups SET group_name = ? WHERE group_id = ?";

		logger.log(Level.INFO, "Updating group: {0}", name);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, name);
			statement.setInt(2, id);
			statement.executeUpdate();
			ResultSet resultSet = statement.getGeneratedKeys();
			resultSet.next();
			return new Group(resultSet.getInt("group_id"), resultSet.getString("group_name"));
		} catch (SQLException e) {
			logger.log(Level.SEVERE, "Error updating group: {0}", e.getMessage());
			throw new DAOException();
		}
	}

	public void delete(int id) throws DAOException {
		String sql = "DELETE FROM groups WHERE group_id = ?";

		logger.log(Level.INFO, "Deleting group: {0}", id);
		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			logger.log(Level.SEVERE, "Error deleting group: {0}", e.getMessage());
			throw new DAOException();
		}
	}
}
