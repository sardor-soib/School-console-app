package ua.foxminded.schoolconsoleapp.domain;

import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.dao.*;

public class SchoolManagerImpl implements SchoolManager {

	private static Logger logger = Logger.getLogger(SchoolManagerImpl.class.getName());
	List<Student> students = null;
	List<Course> courses = null;
	List<Group> groups = null;

	Random random = new Random();

	public SchoolManagerImpl() throws DAOException {
		logger.log(Level.INFO, "Initializing School Manager");
		try {
			DatabaseFacade.initializeTables();
			groups = DatabaseFacade.initializeGroups();
			students = DatabaseFacade.initializeStudents();
			courses = DatabaseFacade.initializeCourses();
			logger.log(Level.INFO, "Database filled successfully");
		} catch (DAOException e) {
			logger.log(Level.SEVERE, "Error filling the database", e);
			throw new DAOException();
		}
		logger.log(Level.INFO, "School Manager initialized successfully");
	}

	public void run() throws DAOException {

		logger.log(Level.INFO, "School Manager is running");
		try {
			assignStudentsToGroups();
			assignStudentsToCourses();
			logger.log(Level.INFO, "Students assigned to groups and courses successfully");
			
			
		} catch (DAOException e) {
			logger.log(Level.SEVERE, "Error during assignment of students to groups or courses", e);
			throw new DAOException();
		}
	}

	public void assignStudentsToCourses() throws DAOException {
		logger.log(Level.INFO, "Assigning students to groups");
		for (Student student : students) {
			for (int i = 0; i < random.nextInt(3) + 1; i++) {
				Course course = courses.get(random.nextInt(courses.size()));
				student.assignToCourse(course);
				logger.log(Level.INFO, String.format("Student %d assigned to course %d", student.getId(), course.getId()));
			}
		}
	}

	public void assignStudentsToGroups() throws DAOException {
		logger.log(Level.INFO, "Assigning students to groups");
		for (Student student : students) {
			Group group = groups.get(random.nextInt(groups.size()));
			student.assignToGroup(group);
			logger.log(Level.INFO, String.format("Student %d assigned to group %d", student.getId(), group.getId()));
		}
	}
}
