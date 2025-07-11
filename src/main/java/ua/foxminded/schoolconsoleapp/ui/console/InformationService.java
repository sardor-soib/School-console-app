package ua.foxminded.schoolconsoleapp.ui.console;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;

public class InformationService {

    private static final Logger logger = LoggerFactory.getLogger(InformationService.class);

    private InformationService() {
        throw new IllegalStateException("Utility class");
    }

    public static void showMenu() {
        logger.info("""
                
                School Manager Menu:
                1. Find groups with ≤ N students
                2. Find students by course name
                3. Add a new student
                4. Delete a student by ID
                5. Add student to a course
                6. Remove student from a course
                0. Exit
                """);
    }

    public static void printGroupResult(List<GroupDto> resultGroups) {
        if (resultGroups.isEmpty()) {
            logger.info("Group(s) not found");
            return;
        }

        logger.info("Groups:");
        resultGroups.forEach(group -> logger.info("{}", group.getName()));
    }

    public static void printStudentResult(StudentDto studentDto) {
        if (studentDto == null || studentDto.getId() == 0) {
            logger.info("Student not found");
        } else {
            logger.info("Student: {} {} with ID: {}", studentDto.getFirstName(), studentDto.getLastName(), studentDto.getId());
        }
    }


    public static void printStudentList(List<StudentDto> students) {
        if (students.isEmpty()) {
            logger.info("Student(s) not found");
            return;
        }

        logger.info("Students:");
        students.forEach(student ->
                logger.info("{} {} {}", student.getId(), student.getFirstName(), student.getLastName())
        );
    }

}
