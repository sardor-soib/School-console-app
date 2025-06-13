package ua.foxminded.schoolconsoleapp.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.schoolconsoleapp.dao.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class SchoolManagerImpl implements SchoolManager {

	private static final Logger logger = LoggerFactory.getLogger(SchoolManagerImpl.class);

	private final StudentDao studentDao;
	private final StudentCourseDao studentCourseDao;
	private final GroupDao groupDao;
	private final CourseDao courseDao;

	private List<Student> students;
	private List<Course> courses;
	private List<Group> groups;
	private final Random random = new Random();
	UserInput userInput = new UserInput(new Scanner(System.in));

	public SchoolManagerImpl(StudentDao studentDao, StudentCourseDao studentCourseDao, GroupDao groupDao,
			CourseDao courseDao) throws DomainException {
		this.studentDao = studentDao;
		this.studentCourseDao = studentCourseDao;
		this.groupDao = groupDao;
		this.courseDao = courseDao;

		try {
			DatabaseFacade.initializeTables();
			this.groups = DatabaseFacade.initializeGroups();
			this.students = DatabaseFacade.initializeStudents();
			this.courses = DatabaseFacade.initializeCourses();
		} catch (DAOException e) {
			logger.error("Error initializing database", e);
			throw new DomainException();
		}
	}

	public void run() throws DomainException {
		
		
		try {
			logger.info("Assigning students to groups and courses...");
			assignStudentsToGroups();
			assignStudentsToCourses();
			showMenu();

			while (true) {
				int choice = userInput.getUserChoice();
				if (choice == 0) {
					logger.info("Exiting School Manager");
					break;
				}
				processChoice(choice);
			}

		} catch (DomainException e) {
			logger.error("Error during School Manager run", e);
			throw new DomainException();
		}
	}

	private void showMenu() {
		logger.info("\nSchool Manager Menu:\n" + "1. Find groups with ≤ N students\n"
				+ "2. Find students by course name\n" + "3. Add a new student\n" + "4. Delete a student by ID\n"
				+ "5. Add student to a course\n" + "6. Remove student from a course\n" + "0. Exit\n");
	}

	void processChoice(int choice) throws DomainException {
		try {
			if (choice == 1) {
				logger.info("Please enter the students number:");
				int studentCount = userInput.getNumber();
				Map<Group, Integer> resultGroups = groupDao.findGroupByStudentCount(studentCount);
				InformationService.printResult(resultGroups);
			} else if (choice == 2) {
				logger.info("Please enter the course name to find students:");
				String courseName = userInput.getStringInput();
				List<Student> resultStudents = studentDao.findStudentsByCourseName(courseName);
				InformationService.printResult(resultStudents);
			} else if (choice == 3) {
				logger.info("Please enter the student's first name and last name:");
				String fullName = userInput.getStringInput();
				String[] name = fullName.split(" ");
				Student newStudent = studentDao.create(name[0], name[1]);
				InformationService.printResult(newStudent);
			} else if (choice == 4) {
				logger.info("Please enter the student ID to delete:");
				int studentId = userInput.getNumber();
				studentDao.delete(studentId);
				logger.info("Student with ID {} deleted", studentId);
			} else if (choice == 5) {
				logger.info("Please enter the student ID and course ID to assign:");
				int studentId = userInput.getNumber();
				int courseId = userInput.getNumber();
				studentCourseDao.assignToCourse(studentId, courseId);
				logger.info("Student with ID {} added to course with ID {}", studentId, courseId);
			} else if (choice == 6) {
				logger.info("Please enter the student ID and course ID to remove:");
				int studentId = userInput.getNumber();
				int courseId = userInput.getNumber();
				studentCourseDao.removeFromCourse(studentId, courseId);
				logger.info("Student with ID {} removed from course with ID {}", studentId, courseId);
			} else {
				logger.warn("Invalid choice. Please try again.");
			}
		} catch (DAOException | SQLException e) {
			logger.error("Error processing choice", e);
			throw new DomainException();
		}
	}

	public void assignStudentsToCourses() throws DomainException {
		
		if (students == null) {
		    throw new DomainException("Students is not initialized");
		}
		
		logger.trace("Assigning students to courses");
		Course course = null;
		try {
			for (Student student : students) {
				Set<Course> assignedCourses = new HashSet<>();
				int courseCount = random.nextInt(3) + 1; // Random number of courses between 1 and 6
				for (int i = 0; i < courseCount; i++) {
					course = courses.get(random.nextInt(courses.size()));
					if (!assignedCourses.contains(course)) {
						studentCourseDao.assignToCourse(student.getId(), course.getId());
						assignedCourses.add(course);
					}
				}
			}
		} catch (DAOException e) {
			logger.error("Error assigning students to courses", e);
			throw new DomainException();
		}
	}

	public void assignStudentsToGroups() throws DomainException {
		logger.trace("Assigning students to groups");

		List<Student> studentsList = new ArrayList<>(this.students);
		List<Group> groupsList = new ArrayList<>(this.groups);

		try {
			while (studentsList.size() > 10 && !groupsList.isEmpty()) {
				int limit = random.nextInt(21) + 10; // Random limit between 10 and 30
				int batchSize = Math.min(limit, studentsList.size());

				List<Student> studentsToAssign = new ArrayList<>(studentsList.subList(0, batchSize));
				Group group = groupsList.get(random.nextInt(groupsList.size()));

				logger.trace("Assigning {} students to group {}", studentsToAssign.size(), group.getId());
				for (Student student : studentsToAssign) {
					student.assignToGroup(group); // May throw DAOException
					logger.trace("Student {} assigned to group {}", student.getId(), group.getId());
				}
				studentsList.subList(0, batchSize).clear();
				groupsList.remove(group);
			}
		} catch (DAOException e) {
			logger.error("Error assigning students to groups", e);
			throw new DomainException();
		}
	}

}
