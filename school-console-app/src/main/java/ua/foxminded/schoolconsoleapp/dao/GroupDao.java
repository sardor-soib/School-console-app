package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import ua.foxminded.schoolconsoleapp.domain.Group;

public interface GroupDao {
	Group create(String name) throws DAOException;
    Group getByID(int id) throws DAOException;
    List<Group> findByNameCriteria(String criteria) throws DAOException;
    Group update(int id, String name) throws DAOException;
    void delete(int id) throws DAOException;
}
