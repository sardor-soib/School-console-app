package ua.foxminded.schoolconsoleapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.*;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.StudentDto;

import java.util.*;

@Component
public class SchoolManagerImpl implements SchoolManager {

    private static final Logger logger = LoggerFactory.getLogger(SchoolManagerImpl.class);

    private final GroupService groupService;
    private final StudentService studentService;
    private final CourseService courseService;
    private final Random random = new Random();
    UserInput userInput = new UserInput(new Scanner(System.in));
    private List<GroupDto> groups;
    private List<StudentDto> students;
    private List<CourseDto> courses;

    @Autowired
    public SchoolManagerImpl(GroupDao groupDao, StudentDao studentDao, CourseDao courseDao, StudentCourseDao studentCourseDao) {
        this.groupService = new GroupServiceImpl(groupDao);
        this.studentService = new StudentServiceImpl(studentDao, studentCourseDao);
        this.courseService = new CourseServiceImpl(courseDao);
    }

    public void initializeData() throws DomainException {
        logger.trace("Initializing students, courses, and groups...");
        try {
            this.groups = groupService.getAll().orElse(new ArrayList<>());
            this.students = studentService.getAll().orElse(new ArrayList<>());
            this.courses = courseService.getAll().orElse(new ArrayList<>());
        } catch (DAOException e) {
            logger.error("Error initializing data", e);
            throw new DomainException();
        }
        logger.trace("Initialization complete: {} students, {} courses, {} groups",
                students.size(), courses.size(), groups.size());
    }

    public void run() throws DomainException {
        try {
            initializeData();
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

    public void processChoice(int choice) throws DomainException {
        try {
            if (choice == 1) {
                logger.info("Please enter the students number:");
                int studentCount = userInput.getNumber();
                Optional<List<GroupDto>> resultGroups = groupService.findGroupsByStudentCount(studentCount);
                InformationService.printGroupResult(resultGroups);
            } else if (choice == 2) {
                logger.info("Please enter the course name to find students:");
                String courseName = userInput.getStringInput();
                Optional<List<Student>> resultStudents = studentService.findByCourseName(courseName);
                InformationService.printStudentList(resultStudents);
            } else if (choice == 3) {
                logger.info("Please enter the student's first name and last name:");
                String fullName = userInput.getStringInput();
                String[] name = fullName.split(" ");
                Student newStudent = studentService.create(name[0], name[1]);
                InformationService.printStudent(newStudent);
            } else if (choice == 4) {
                logger.info("Please enter the student ID to delete:");
                int studentId = userInput.getNumber();
                studentService.delete(studentId);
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
        } catch (DAOException e) {
            logger.error("Error processing choice", e);
            throw new DomainException();
        }
    }

    public void assignStudentsToCourses() throws DomainException {

        if (students == null) {
            throw new DomainException("Students is not initialized");
        }

        logger.trace("Assigning students to courses");
        Course course;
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

        StudentService studentService = new StudentServiceImpl(studentDao);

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
                    studentService.assignToGroup(student, group);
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
	
