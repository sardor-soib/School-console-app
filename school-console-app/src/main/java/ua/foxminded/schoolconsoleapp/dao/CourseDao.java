package ua.foxminded.schoolconsoleapp.dao;

import java.util.List;
import ua.foxminded.schoolconsoleapp.domain.Course;

public interface CourseDao {
	Course create(String name, String description) throws DAOException;

	Course getByID(int id) throws DAOException;

	public List<Course> findByNameCriteria(String criteria) throws DAOException;

	Course update(int id, String name, String description) throws DAOException;

	void delete(int id) throws DAOException;

}
