package ua.foxminded.schoolconsoleapp.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.dao.*;

public class Main {
	
	private static Logger logger = LoggerFactory.getLogger(Main.class);
	
	public static void main(String[] args) throws DomainException {

		DatabaseManager.setDatabaseEnvironment(System.getProperty("db.env", "postgres")); 
		
		GroupDao groupDao = new GroupDaoImpl();
		CourseDao courseDao = new CourseDaoImpl();
		StudentDao studentDao = new StudentDaoImpl();
		StudentCourseDao studentCourseDao = new StudentCourseDaoImpl();

		try {
			SchoolManager schoolManager = new SchoolManagerImpl(studentDao, studentCourseDao, groupDao, courseDao);
			schoolManager.run();
		} catch (DomainException e) {
			logger.error("Error initializing school manager", e);
			throw new DomainException();
		}
	}
}
