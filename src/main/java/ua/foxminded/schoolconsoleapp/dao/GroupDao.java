package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.util.List;
import java.util.Optional;

public interface GroupDao {

    @Transactional
    GroupEntity create(GroupEntity group) throws DAOException;

    @Transactional
    Optional<GroupEntity> getByID(long id) throws DAOException;

    @Transactional
    Optional<List<GroupEntity>> findByName(String name) throws DAOException;

    @Transactional
    Optional<List<GroupEntity>> findGroupsByStudentCount(int count) throws DAOException;

    @Transactional
    GroupEntity update(GroupEntity group) throws DAOException;

    @Transactional
    void delete(GroupEntity group) throws DAOException;

    @Transactional
    Optional<List<GroupEntity>> getAll() throws DAOException;
}
