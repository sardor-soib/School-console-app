package ua.foxminded.schoolconsoleapp.dao.student;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.group.GroupEntity;

import java.util.List;
import java.util.Optional;

public interface StudentDao {

    @Transactional
    StudentEntity create(StudentEntity student) throws DAOException;

    @Transactional
    Optional<StudentEntity> getByID(int id) throws DAOException;

    @Transactional
    Optional<List<StudentEntity>> findByName(String firstName, String lastName) throws DAOException;

    @Transactional
    Optional<List<StudentEntity>> findByCourseName(String courseName) throws DAOException;

    @Transactional
    StudentEntity update(StudentEntity student) throws DAOException;

    @Transactional
    void assignToGroup(StudentEntity student, GroupEntity group) throws DAOException;

    @Transactional
    boolean isAssignedToGroup(StudentEntity student, GroupEntity group) throws DAOException;

    @Transactional
    void delete(StudentEntity student) throws DAOException;

    @Transactional
    Optional<List<StudentEntity>> getAll() throws DAOException;


}
