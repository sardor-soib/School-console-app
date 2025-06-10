package ua.foxminded.schoolconsoleapp.dao;

import java.sql.SQLException;
import java.util.List;
import ua.foxminded.schoolconsoleapp.domain.Student;

public interface StudentDao {
	Student create(String firstName, String lastName) throws DAOException;

	Student getByID(int id) throws DAOException;

	List<Student> findByNameCriteria(String criteria) throws DAOException;

	Student update(int id, String firstName, String lastName) throws DAOException;

	void assignToGroup(int studentId, int groupId) throws DAOException;

	void delete(int id) throws DAOException;

	List<Student> findStudentsByCourseName(String courseName) throws SQLException;

}
