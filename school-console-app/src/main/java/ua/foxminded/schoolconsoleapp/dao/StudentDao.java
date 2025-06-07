package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import ua.foxminded.schoolconsoleapp.domain.Student;

public interface StudentDao {
    Student create(String name) throws DAOException;
    Student getByID(int id) throws DAOException;
    List<Student> findByName(String name) throws DAOException;
    Student update(int id, String name) throws DAOException;
    void delete(int id) throws DAOException;
}
