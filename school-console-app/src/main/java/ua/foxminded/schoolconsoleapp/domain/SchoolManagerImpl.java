package ua.foxminded.schoolconsoleapp.domain;

import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.dao.*;

public class SchoolManagerImpl {

	private static Logger log = Logger.getLogger(SchoolManagerImpl.class.getName());
	List<Student> students = null;
	List<Course> courses = null;
	List<Group> groups = null;

	public SchoolManagerImpl() throws DAOException {
		log.log(Level.INFO, "Initializing School Manager");
		try {
			students = DataBaseFiller.initializeStudents();
			courses = DataBaseFiller.initializeCourses();
			groups = DataBaseFiller.initializeGroups();
			log.log(Level.INFO, "Database filled successfully");
		} catch (DAOException e) {
			log.log(Level.SEVERE, "Error filling the database", e);
			throw new DAOException();
		}
		log.log(Level.INFO, "School Manager initialized successfully");
	}

	public void run() {
		StudentCourseDao studentCourseDao = new StudentCourseDaoImpl();
		log.log(Level.INFO, "School Manager is running");
		try {
			log.log(Level.INFO, "Assigning courses to students");
			Random random = new Random(3);
			
			for (Student student : students) {
				
			}

		} catch (Exception e) {
			log.log(Level.SEVERE, "An error occurred while running the School Manager", e);
		}

	}
}
