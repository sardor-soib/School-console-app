package ua.foxminded.schoolconsoleapp.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import ua.foxminded.schoolconsoleapp.domain.Group;

public interface GroupDao {

	Group create(String name) throws DAOException;

	Group getByID(int id) throws DAOException;

	List<Group> findByNameCriteria(String criteria) throws DAOException;

	Group update(int id, String name) throws DAOException;

	void delete(int id) throws DAOException;

	Map<Group, Integer> findGroupsWithStudentCount(int count) throws SQLException, DAOException;
}
