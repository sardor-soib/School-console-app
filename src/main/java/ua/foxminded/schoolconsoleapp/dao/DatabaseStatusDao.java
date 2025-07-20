package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

public interface DatabaseStatusDao {

    boolean isDataExists() throws DAOException;
}
