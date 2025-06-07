package ua.foxminded.schoolconsoleapp.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.dao.*;

public class DataBaseFiller {

	private static Logger logger = Logger.getLogger(DataBaseFiller.class.getName());

	private static String[] groupNames = { "AB-12", "CD-34", "EF-56", "GH-78", "IJ-90", "KL-21", "MN-43", "OP-65",
			"QR-87", "ST-09" };

	private static String[] courses = { "Mathematics", "Physics", "Chemistry", "Biology", "English Literature",
			"History", "Computer Science", "Geography", "Art", "Physical Education" };

	private static String[] firstNames = { "Alexander", "Sophia", "Benjamin", "Olivia", "William", "Emma", "James",
			"Ava", "Michael", "Isabella", "Daniel", "Mia", "Matthew", "Charlotte", "David", "Amelia", "Joseph",
			"Harper", "Samuel", "Evelyn" };

	private static String[] surNames = { "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
			"Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson", "Thomas", "Taylor",
			"Moore", "Jackson", "Martin" };

	private DataBaseFiller() {
		throw new IllegalStateException("Utility class");
	}

	private static List<String> getStudentNames() throws DAOException {
		List<String> studentNames = new ArrayList<>(200);
		Random random = new Random(20);

		try {
			for (int i = 0; i < 200; i++) {
				studentNames.add(String.format("%s %s", firstNames[random.nextInt()], surNames[random.nextInt()]));
			}
		} catch (Exception e) {
			logger.severe("Error generating student names: " + e.getMessage());
			throw new DAOException();
		}
		return studentNames;
	}

	static List<Student> initializeStudents() throws DAOException {

		StudentDaoImpl studentDao = new StudentDaoImpl();
		List<Student> students = new ArrayList<>(200);

		logger.info("Initializing students...");
		for (String name : getStudentNames()) {
			try {
				students.add(studentDao.create(name));
			} catch (DAOException e) {
				logger.severe("Error initializing students: " + e.getMessage());
				throw new DAOException();
			}
		}
		return students;
	}

	static List<Course> initializeCourses() throws DAOException {
		CourseDaoImpl courseDao = new CourseDaoImpl();
		List<Course> courseList = new ArrayList<>(10);

		logger.info("Initializing courses...");
		for (String courseName : courses) {
			try {
				courseList.add(courseDao.create(courseName, "Description for " + courseName));
			} catch (DAOException e) {
				logger.severe("Error initializing courses: " + e.getMessage());
				throw new DAOException();
			}
		}
		return courseList;
	}

	static List<Group> initializeGroups() throws DAOException {
		GroupDaoImpl groupDao = new GroupDaoImpl();
		List<Group> groupList = new ArrayList<>(10);

		for (String groupName : groupNames) {
			logger.log(Level.INFO, "Creating group: {0}", groupName);
			try {
				groupList.add(groupDao.create(groupName));
			} catch (DAOException e) {

				logger.log(Level.SEVERE, "Error creating course: {0}", e.getMessage());
				throw new DAOException();
			}
		}
		return groupList;
	}
}
