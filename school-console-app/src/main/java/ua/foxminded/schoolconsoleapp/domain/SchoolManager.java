package ua.foxminded.schoolconsoleapp.domain;

public interface SchoolManager {
	void run() throws DomainException;

	void assignStudentsToCourses() throws DomainException;

	void assignStudentsToGroups() throws DomainException;
}
