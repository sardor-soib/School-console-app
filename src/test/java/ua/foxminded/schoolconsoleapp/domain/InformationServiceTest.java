package ua.foxminded.schoolconsoleapp.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.*;
import uk.org.lidalia.slf4jtest.*;

import static uk.org.lidalia.slf4jtest.LoggingEvent.info;

class InformationServiceTest {

    private static TestLogger logger = TestLoggerFactory.getTestLogger(InformationService.class);

    @BeforeEach
    void clearLogs() {
        logger.clear();
    }

    @Test
    void testPrintResultWithEmptyGroupMap() {
        InformationService.printResult(Collections.emptyMap());
        assertTrue(logger.getLoggingEvents().contains(info("Group(s) not found")));
    }

    @Test
    void testPrintResultWithGroupMap() {
        Group group = new Group(1, "Test Group");;

        Map<Group, Integer> groupMap = new HashMap<>();
        groupMap.put(group, 5);

        InformationService.printResult(groupMap);

        assertTrue(logger.getLoggingEvents().stream()
                .anyMatch(event -> event.getMessage().contains("id 1, name Test Group with student count: 5")));
    }

    @Test
    void testPrintResultWithEmptyStudentList() {
        InformationService.printResult(Collections.emptyList());
        assertTrue(logger.getLoggingEvents().contains(info("Student(s) not found")));
    }

    @Test
    void testPrintResultWithStudentList() {
        Student student = new Student(10, "John", "Doe");

        InformationService.printResult(Collections.singletonList(student));

        assertTrue(logger.getLoggingEvents().stream()
                .anyMatch(event -> event.getMessage().contains("10 John Doe")));
    }

    @Test
    void testPrintResultWithNullStudent() {
        InformationService.printResult((Student) null);
        assertTrue(logger.getLoggingEvents().contains(info("Student not found")));
    }

    @Test
    void testPrintResultWithValidStudent() {
        Student student = new Student(1, "Jane", "Smith");

        InformationService.printResult(student);

        assertTrue(logger.getLoggingEvents().stream()
                .anyMatch(event -> event.getMessage().contains("Student: Jane Smith with ID: 1")));
    }
}
