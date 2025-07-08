package ua.foxminded.schoolconsoleapp.dao;

public interface StudentCourseDao {
    boolean isAssignedToCourse(StudentEntity student, CourseEntity course) throws DAOException;

    void assignToCourse(StudentEntity student, CourseEntity course) throws DAOException;

    void removeFromCourse(StudentEntity student, CourseEntity course) throws DAOException;
}
