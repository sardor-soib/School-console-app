package ua.foxminded.schoolconsoleapp.domain;

import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDaoImpl;

public class Student {

	Logger logger = Logger.getLogger(Student.class.getName());

	private int id;
	private String name;
	private int groupId;

	public Student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public void assignToCourse(Course course) throws DAOException {
		StudentCourseDao studentCourseDao = new StudentCourseDaoImpl();

		try {
			studentCourseDao.assignToCourse(this, course);
		} catch (DAOException e) {
			logger.log(Level.SEVERE, "Error while assigning student to course", e);
			throw new DAOException();
		}
	}

	public void assignToGroup(Group group) throws DAOException {
		this.groupId = group.getId();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
