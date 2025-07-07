package ua.foxminded.schoolconsoleapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.schoolconsoleapp.dao.Group;
import ua.foxminded.schoolconsoleapp.dao.Student;

import java.util.List;
import java.util.Optional;

public class InformationService {

    private static final Logger logger = LoggerFactory.getLogger(InformationService.class);

    private InformationService() {
        throw new IllegalStateException("Utility class");
    }

    public static void printGroupResult(Optional<List<Group>> resultGroups) {
        resultGroups.ifPresentOrElse(
                groups -> {
                    if (groups.isEmpty()) {
                        logger.info("Group(s) not found");
                    } else {
                        logger.info("Groups:");
                        groups.forEach(group -> logger.info("{}", group.getName()));
                    }
                },
                () -> logger.info("Group(s) not found")
        );
    }

    public static void printStudentList(List<Student> students) {
        if (students == null || students.isEmpty()) {
            logger.info("Student(s) not found");
        } else {
            logger.info("Students:");
            students.forEach(student -> logger.info("{} {} {}", student.getId(), student.getFirstName(), student.getLastName()));
        }
    }

    public static void printStudent(Student student) {
        if (student == null || student.getId() == 0) {
            logger.info("Student not found");
        } else {
            logger.info("Student: {} {} with ID: {}", student.getFirstName(), student.getLastName(), student.getId());
        }
    }

    public static void printStudentList(Optional<List<Student>> optionalStudents) {
        optionalStudents.ifPresentOrElse(
                InformationService::printStudentList,
                () -> logger.info("Student(s) not found")
        );
    }
}
