package ua.foxminded.schoolconsoleapp.dao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.ibatis.jdbc.ScriptRunner;

import ua.foxminded.schoolconsoleapp.domain.Course;
import ua.foxminded.schoolconsoleapp.domain.Group;
import ua.foxminded.schoolconsoleapp.domain.Student;

public class DatabaseFacade {

	private DatabaseFacade() {
		throw new IllegalStateException("Utility class");
	}

	private static Logger logger = Logger.getLogger(DatabaseFacade.class.getName());

	private static String[] groupNames = { "AB-12", "CD-34", "EF-56", "GH-78", "IJ-90", "KL-21", "MN-43", "OP-65",
			"QR-87", "ST-09" };

	private static String[] courses = { "Mathematics", "Physics", "Chemistry", "Biology", "English Literature",
			"History", "Computer Science", "Geography", "Art", "Physical Education" };

	private static String[] firstNames = { "Alexander", "Sophia", "Benjamin", "Olivia", "William", "Emma", "James",
			"Ava", "Michael", "Isabella", "Daniel", "Mia", "Matthew", "Charlotte", "David", "Amelia", "Joseph",
			"Harper", "Samuel", "Evelyn" };

	private static String[] lastNames = { "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
			"Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson", "Thomas", "Taylor",
			"Moore", "Jackson", "Martin" };

	static Random random = new Random();

	public static void initializeTables() throws DAOException {

		ScriptRunner scriptRunner = null;
		String sql = "SET search_path TO school;";

		try (Connection connection = DaoFactory.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql);
					BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/table-creation.sql"));) {
			logger.log(Level.INFO, "Filling the database with initial data");
			statement.execute();
			scriptRunner = new ScriptRunner(connection);
			scriptRunner.runScript(reader);

		} catch (Exception e) {
			throw new DAOException("Error initializing database tables", e);
		} finally {
			try {
				if (scriptRunner != null) {
					scriptRunner.closeConnection();
				}
			} catch (Exception e) {
				logger.log(Level.SEVERE, "Error closing ScriptRunner connection", e);
			}
		}
	}

	public static List<Student> initializeStudents() throws DAOException {

		StudentDaoImpl studentDao = new StudentDaoImpl();
		List<Student> students = new ArrayList<>(200);

		logger.info("Initializing students...");
		for (int i = 0; i < 20; i++) {
			try {
				String firstName = firstNames[random.nextInt(firstNames.length)];
				String lastName = lastNames[random.nextInt(lastNames.length)];
				students.add(studentDao.create(firstName, lastName));
				
			} catch (DAOException e) {
				logger.log(Level.SEVERE, "Error initializing students: {0}", e.getMessage());
				throw new DAOException();
			}
		}
		return students;
	}

	public static List<Course> initializeCourses() throws DAOException {
		CourseDaoImpl courseDao = new CourseDaoImpl();
		List<Course> courseList = new ArrayList<>(10);

		logger.info("Initializing courses...");
		for (String courseName : courses) {
			try {
				courseList.add(courseDao.create(courseName, "Description for " + courseName));
			} catch (DAOException e) {
				logger.log(Level.SEVERE, "Error creating course: {0}", e.getMessage());
				throw new DAOException();
			}
		}
		return courseList;
	}

	public static List<Group> initializeGroups() throws DAOException {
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