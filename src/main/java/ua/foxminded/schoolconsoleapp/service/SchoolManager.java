package ua.foxminded.schoolconsoleapp.service;

public interface SchoolManager {

    void run() throws DomainException;

    void assignStudentsToCourses() throws DomainException;

    void assignStudentsToGroups() throws DomainException;
}
