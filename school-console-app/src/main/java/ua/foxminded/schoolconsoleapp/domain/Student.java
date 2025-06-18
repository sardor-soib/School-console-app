package ua.foxminded.schoolconsoleapp.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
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
		this.lastName = lastName;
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

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public int getGroupId() {
		return groupId;
	}
}
