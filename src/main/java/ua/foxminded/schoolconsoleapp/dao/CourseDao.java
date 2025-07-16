package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.util.List;
import java.util.Optional;

public interface CourseDao {
    @Transactional
    CourseEntity create(CourseEntity course) throws DAOException;

    @Transactional
    Optional<CourseEntity> getByID(int id) throws DAOException;

    @Transactional
    Optional<List<CourseEntity>> findByName(String name) throws DAOException;

    @Transactional
    CourseEntity update(CourseEntity course) throws DAOException;

    @Transactional
    void delete(CourseEntity course) throws DAOException;

    @Transactional
    Optional<List<CourseEntity>> getAll() throws DAOException;

}
