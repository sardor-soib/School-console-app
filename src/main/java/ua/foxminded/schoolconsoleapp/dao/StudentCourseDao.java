package ua.foxminded.schoolconsoleapp.dao;

public interface StudentCourseDao {
    boolean isAssignedToCourse(int studentId, int courseId) throws DAOException;

    void assignToCourse(int studentId, int courseId) throws DAOException;

    void removeFromCourse(int studentId, int courseId) throws DAOException;
}
