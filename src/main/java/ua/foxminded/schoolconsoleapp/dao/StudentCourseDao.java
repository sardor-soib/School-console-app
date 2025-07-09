package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.dao.course.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.student.StudentEntity;

public interface StudentCourseDao {
    boolean isAssignedToCourse(StudentEntity student, CourseEntity course) throws DAOException;

    void assignToCourse(StudentEntity student, CourseEntity course) throws DAOException;

    void removeFromCourse(StudentEntity student, CourseEntity course) throws DAOException;
}
