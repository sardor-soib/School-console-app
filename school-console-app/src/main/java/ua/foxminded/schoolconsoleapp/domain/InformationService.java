package ua.foxminded.schoolconsoleapp.domain;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InformationService {

	private InformationService() {
		throw new IllegalStateException("Utility class");
	}

	private static final Logger logger = LoggerFactory.getLogger(InformationService.class);

	public static void printResult(Map<Group, Integer> result) {

		if (result.isEmpty()) {
			logger.info("Group(s) not found");
		} else {
			logger.info("Groups:\n");
			for (Entry<Group, Integer> entry : result.entrySet()) {
				logger.info("id {}, name {} with student count: {}", entry.getKey().getId(), entry.getKey().getName(),
						entry.getValue());
			}
		}
	}

	public static void printResult(List<Student> result) {

		if (result.isEmpty()) {
			logger.info("Student(s) not found");
		} else {
			logger.info("Students:\n");
			for (Student student : result) {
				logger.info("{} {} {}", student.getId(), student.getFirstName(), student.getLastName());
			}
		}
	}

	public static void printResult(Student student) {

		if (student == null || student.getId() == 0) {
			logger.info("Student not found");
		} else {
			logger.info("Student: {} {} with ID: {}", student.getFirstName(), student.getLastName(), student.getId());
		}
	}

}
