package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ua.foxminded.schoolconsoleapp.domain.Course;
import ua.foxminded.schoolconsoleapp.domain.Group;
import ua.foxminded.schoolconsoleapp.domain.Student;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseFacadeTest {

	@BeforeAll
	static void setupDatabase() throws Exception {
		DatabaseTestHelper.setDataSource();
		DatabaseFacade.initializeTables();
	}

	@Test
	void testInitializeStudentsReturns200Students() throws DAOException {
		List<Student> students = DatabaseFacade.initializeStudents();
		assertEquals(200, students.size());
		for (Student student : students) {
			assertNotNull(student.getFirstName());
			assertNotNull(student.getLastName());
		}
	}

	@Test
	void testInitializeCoursesReturns10Courses() throws DAOException {
		List<Course> courses = DatabaseFacade.initializeCourses();
		assertEquals(10, courses.size());
		for (Course course : courses) {
			assertNotNull(course.getName());
			assertTrue(course.getDescription().startsWith("Description for"));
		}
	}

	@Test
	void testInitializeGroupsReturns10Groups() throws DAOException {
		List<Group> groups = DatabaseFacade.initializeGroups();
		assertEquals(10, groups.size());
		for (Group group : groups) {
			assertNotNull(group.getName());
			assertTrue(group.getName().matches("[A-Z]{2}-\\d{2}"));
		}
	}
}
