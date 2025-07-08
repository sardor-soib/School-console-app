package ua.foxminded.schoolconsoleapp.dao;

public interface DatabaseStatusDao {

    boolean isDataExists() throws DAOException;
}
