package ua.foxminded.schoolconsoleapp.dao;

import ua.foxminded.schoolconsoleapp.domain.Course;
import ua.foxminded.schoolconsoleapp.domain.Student;

public interface StudentCourseDao {
    void assignToCourse(Student student, Course course) throws DAOException;
}