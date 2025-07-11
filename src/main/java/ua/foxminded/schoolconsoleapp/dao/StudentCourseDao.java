package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

public interface StudentCourseDao {
    boolean isAssignedToCourse(StudentEntity student, CourseEntity course) throws DAOException;

    void assignToCourse(StudentEntity student, CourseEntity course) throws DAOException;

    void removeFromCourse(StudentEntity student, CourseEntity course) throws DAOException;
}
