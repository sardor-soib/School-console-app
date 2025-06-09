package ua.foxminded.schoolconsoleapp.domain;

import ua.foxminded.schoolconsoleapp.dao.DAOException;

public interface SchoolManager {
    void run() throws DAOException;
    void assignStudentsToCourses() throws DAOException;
    void assignStudentsToGroups() throws DAOException;
}
