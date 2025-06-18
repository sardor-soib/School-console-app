package ua.foxminded.schoolconsoleapp.dao;

public interface StudentCourseDao {
	
	public boolean isAssignedToCourse(int studentId, int courseId) throws DAOException;

	public void assignToCourse(int studentId, int courseId) throws DAOException;

	public void removeFromCourse(int studentId, int courseId) throws DAOException;

	
}