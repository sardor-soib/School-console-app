package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import java.util.Optional;

import ua.foxminded.schoolconsoleapp.service.Group;

public interface GroupDao {

    public Group create(String name) throws DAOException;

    public Optional<Group> getByID(int id) throws DAOException;

    public Group update(int id, String name) throws DAOException;

    public void delete(int id) throws DAOException;

    public Optional<List<Group>> findByName(String name) throws DAOException;

    public Optional<List<Group>> findGroupsByStudentCount(int count) throws DAOException;

	Optional<List<Group>> getAll() throws DAOException;
}
