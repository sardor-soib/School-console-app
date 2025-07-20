package ua.foxminded.schoolconsoleapp.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class TestDataProvider {

    private TestDataProvider() {
        throw new IllegalStateException("Utility class");
    }

    private static final String[] firstNames = {
            "Alexander", "Sophia", "Benjamin", "Olivia", "William",
            "Emma", "James", "Ava", "Michael", "Isabella",
            "Daniel", "Mia", "Matthew", "Charlotte", "David",
            "Amelia", "Joseph", "Harper", "Samuel", "Evelyn"};
    private static final String[] lastNames = {
            "Smith", "Johnson", "Williams", "Brown", "Jones",
            "Garcia", "Miller", "Davis", "Rodriguez", "Martinez",
            "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson",
            "Thomas", "Taylor", "Moore", "Jackson", "Martin"};

    private static final List<String> groupNames = Arrays.asList(
            "AB-12", "CD-34", "EF-56", "GH-78", "IJ-90",
            "KL-21", "MN-43", "OP-65", "QR-87", "ST-09"
    );

    private static final List<String> courseNames = Arrays.asList(
            "Mathematics", "Physics", "Chemistry", "Biology", "History",
            "Geography", "Literature", "Computer Science", "Art", "Music"
    );

    private static final Random random = new Random();

    private static final Logger logger = LoggerFactory.getLogger(TestDataProvider.class);

    static List<StudentEntity> getTestStudents() {
        logger.trace("Generating test students data");
        return java.util.stream.IntStream.range(0, 200)
                .mapToObj(i -> new StudentEntity(
                        null,
                        firstNames[random.nextInt(firstNames.length)],
                        lastNames[random.nextInt(lastNames.length)]
                ))
                .toList();
    }

    static List<GroupEntity> getTestGroups() {
        logger.trace("Generating test groups data");
        return groupNames.stream()
                .map(name -> new GroupEntity(null, name)).toList();
    }

    static List<CourseEntity> getTestCourses() {
        logger.trace("Generating test courses data");
        return courseNames.stream()
                .map(name -> new CourseEntity(null, name, "Description for " + name)).toList();
    }
}
