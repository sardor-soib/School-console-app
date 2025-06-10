package ua.foxminded.schoolconsoleapp.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDaoImpl;
import ua.foxminded.schoolconsoleapp.dao.StudentDaoImpl;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;

public class Student {

	private static Logger logger = LoggerFactory.getLogger(Student.class);
	
	private int id;
	private String firstName;
	private String lastName;
	private int groupId;

	public Student(int id, String fristName, String lastName) {
		this.id = id;
		this.firstName = fristName;
		this.setLastName(lastName);
	}

	public void assignToCourse(Course course) throws DAOException {
		StudentCourseDao studentCourseDao = new StudentCourseDaoImpl();

		try {
			studentCourseDao.assignToCourse(this, course);
		} catch (DAOException e) {
			logger.error("Error while assigning student to course", e);
			throw new DAOException();
		}
	}

	public void assignToGroup(Group group) throws DAOException {
		StudentDao studentDao = new StudentDaoImpl();
		try {
			this.groupId = group.getId();
			studentDao.assignToGroup(this.id, group.getId());
		} catch (Exception e) {
			logger.error("Error while assigning student to group", e);
			throw new DAOException();
		}
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getGroupId() {
		return groupId;
	}
}
