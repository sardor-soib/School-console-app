package ua.foxminded.schoolconsoleapp.domain;

import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.dao.*;

public class SchoolManagerImpl {

	private static Logger logger = Logger.getLogger(SchoolManagerImpl.class.getName());
	List<Student> students = null;
	List<Course> courses = null;
	List<Group> groups = null;

	Random random = new Random();

	public SchoolManagerImpl() throws DAOException {
		logger.log(Level.INFO, "Initializing School Manager");
		try {
			students = DataBaseFiller.initializeStudents();
			courses = DataBaseFiller.initializeCourses();
			groups = DataBaseFiller.initializeGroups();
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
			logger.log(Level.INFO, "Assigning students to courses and groups");
			for (Student student : students) {
				for (int i = 0; i < random.nextInt(3) + 1; i++) {
					Course course = courses.get(random.nextInt(courses.size()));
					student.assignToCourse(course);
					logger.log(Level.INFO, String.format("Course %d assigned to student %d", course.getId(), student.getId()));
				}
				
				Group group = groups.get(random.nextInt(groups.size()));
			}

		} catch (DAOException e) {
			logger.log(Level.SEVERE, "An error occurred while running the School Manager", e);
		}

	}
}
