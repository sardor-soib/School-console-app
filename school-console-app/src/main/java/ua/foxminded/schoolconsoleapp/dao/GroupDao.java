package ua.foxminded.schoolconsoleapp.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import ua.foxminded.schoolconsoleapp.domain.Group;

public interface GroupDao {

    public Group create(String name) throws DAOException;

    public Group getByID(int id) throws DAOException;

    public List<Group> findByNameCriteria(String criteria) throws DAOException;

    public Group update(int id, String name) throws DAOException;

    public void delete(int id) throws DAOException;

    public Map<Group, Integer> findGroupByStudentCount(int count) throws SQLException, DAOException;
}
