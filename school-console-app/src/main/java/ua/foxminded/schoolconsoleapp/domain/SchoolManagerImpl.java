package ua.foxminded.schoolconsoleapp.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.dao.*;

public class SchoolManagerImpl implements SchoolManager {

	private static Logger logger = LoggerFactory.getLogger(SchoolManagerImpl.class);

	List<Student> students = null;
	List<Course> courses = null;
	List<Group> groups = null;
	Random random = new Random();

	public SchoolManagerImpl() throws DAOException {
		logger.trace("Initializing School Manager");
		logger.trace("Filling the database with initial data");
		try {
			DatabaseFacade.initializeTables();
			groups = DatabaseFacade.initializeGroups();
			students = DatabaseFacade.initializeStudents();
			courses = DatabaseFacade.initializeCourses();
			logger.trace("Database filled successfully");
		} catch (DAOException e) {
			logger.error("Error initializing database", e);
			throw new DAOException();
		}
		logger.trace("School Manager initialized successfully");
	}

	public void run() throws DAOException {
		
		String menu = """
				1. Find groups with ≤ N students
				2.  Find students by course name
				3. Add a new student
				4. Delete a student by ID
				5. Add student to a course
				6. Remove student from a course
				10. Exit
				""";

		logger.trace("School Manager is running");
		try {
			assignStudentsToGroups();
			assignStudentsToCourses();
			
			UserInput userInput = new UserInput();
			
			logger.trace("Students assigned to groups and courses successfully");
			
			logger.info(menu);

		}catch (DAOException e) {
			logger.error("Error during School Manager run", e);
			throw new DAOException();
		}
	}

	public void assignStudentsToCourses() throws DAOException {
		logger.trace("Assigning students to groups");
		for (Student student : students) {
			for (int i = 0; i < random.nextInt(3) + 1; i++) {
				Course course = courses.get(random.nextInt(courses.size()));
				student.assignToCourse(course);
				logger.trace("Student {} assigned to course {}", student.getId(), course.getId());
			}
		}
	}

	public void assignStudentsToGroups() throws DAOException {
		logger.trace("Assigning students to groups");
		for (Student student : students) {
			Group group = groups.get(random.nextInt(groups.size()));
			student.assignToGroup(group);
			logger.trace("Student {} assigned to group {}", student.getId(), group.getId());
		}
	}
}
