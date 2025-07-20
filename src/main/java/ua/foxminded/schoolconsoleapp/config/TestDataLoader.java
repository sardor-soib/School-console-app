package ua.foxminded.schoolconsoleapp.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.schoolconsoleapp.dao.CourseRepository;
import ua.foxminded.schoolconsoleapp.dao.GroupRepository;
import ua.foxminded.schoolconsoleapp.dao.StudentRepository;

@Component
@EnableTransactionManagement
@Order(1)
public class TestDataLoader implements ApplicationRunner {

    private final StudentRepository studentRepository;

    private final GroupRepository groupRepository;

    private final CourseRepository courseRepository;

    private static final Logger logger = LoggerFactory.getLogger(TestDataLoader.class);


    public TestDataLoader(StudentRepository studentRepository,
                          GroupRepository groupRepository,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            logger.trace("Starting test data loading...");
            loadTestData();
        } catch (Exception e) {
            logger.error("Failed to load test data: {}", e.getMessage(), e);
            System.exit(1);
        }
    }

    private void loadTestData() {
        if (studentRepository.count() == 0) {
            logger.trace("Loading test students data...");
            studentRepository.saveAll(TestDataProvider.getTestStudents());
        }
        if (groupRepository.count() == 0) {
            logger.trace("Loading test groups data...");
            groupRepository.saveAll(TestDataProvider.getTestGroups());
        }
        if (courseRepository.count() == 0) {
            logger.trace("Loading test courses data...");
            courseRepository.saveAll(TestDataProvider.getTestCourses());
        }
    }
}
