package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.service.Group;

import java.util.List;
import java.util.Optional;

public interface GroupDao {

    Group create(String name) throws DAOException;

    Optional<Group> getByID(int id) throws DAOException;

    Group update(int id, String name) throws DAOException;

    void delete(int id) throws DAOException;

    Optional<List<Group>> findByName(String name) throws DAOException;

    Optional<List<Group>> findGroupsByStudentCount(int count) throws DAOException;

    Optional<List<Group>> getAll() throws DAOException;
}
