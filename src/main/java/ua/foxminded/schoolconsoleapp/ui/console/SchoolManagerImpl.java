package ua.foxminded.schoolconsoleapp.ui.console;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.CourseService;
import ua.foxminded.schoolconsoleapp.service.GroupService;
import ua.foxminded.schoolconsoleapp.service.StudentEnrollmentService;
import ua.foxminded.schoolconsoleapp.service.StudentService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.SchoolManager;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class SchoolManagerImpl implements SchoolManager {

    private static final Logger logger = LoggerFactory.getLogger(SchoolManagerImpl.class);

    private final GroupService groupService;
    private final StudentService studentService;
    private final CourseService courseService;
    private final StudentEnrollmentService studentEnrollmentService;
    UserInput userInput = new UserInput(new Scanner(System.in));
    private List<GroupDto> groups;
    private List<StudentDto> students;
    private List<CourseDto> courses;

    @Autowired
    public SchoolManagerImpl(StudentService studentService, GroupService groupService, CourseService courseService, StudentEnrollmentService studentEnrollmentService) {
        this.studentService = studentService;
        this.groupService = groupService;
        this.courseService = courseService;
        this.studentEnrollmentService = studentEnrollmentService;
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
            studentEnrollmentService.enrollStudentsToCourses(students, courses);
            studentEnrollmentService.enrollStudentsToGroups(students, groups);
            InformationService.showMenu();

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

    public void processChoice(int choice) throws DomainException {
        try {
            if (choice == 1) {
                logger.info("Please enter the students number:");
                int studentCount = userInput.getNumber();
                Optional<List<GroupDto>> resultGroups = groupService.findGroupsByStudentCount(studentCount);
                resultGroups.ifPresent(InformationService::printGroupResult);
            } else if (choice == 2) {
                logger.info("Please enter the course name to find students:");
                String courseName = userInput.getStringInput();
                CourseDto courseDto = CourseDto.builder().name(courseName).build();
                Optional<List<StudentDto>> resultStudents = studentService.findByCourseName(courseDto);
                resultStudents.ifPresent(InformationService::printStudentList);
            } else if (choice == 3) {
                logger.info("Please enter the student's first name and last name:");
                String fullName = userInput.getStringInput();
                String[] name = fullName.split(" ");
                StudentDto studentDto = StudentDto.builder().firstName(name[0]).lastName(name[1]).build();
                StudentDto newStudent = studentService.create(studentDto);
                InformationService.printStudentResult(newStudent);
            } else if (choice == 4) {
                logger.info("Please enter the student ID to delete:");
                Long studentId = userInput.getNumberAsLong();
                StudentDto studentDto = StudentDto.builder().id(studentId).build();
                studentService.delete(studentDto);
                logger.info("Student with ID {} deleted", studentId);
            } else if (choice == 5) {
                logger.info("Please enter the student ID and course ID to assign:");
                Long studentId = userInput.getNumberAsLong();
                Long courseId = userInput.getNumberAsLong();
                StudentDto studentDto = StudentDto.builder().id(studentId).build();
                CourseDto courseDto = CourseDto.builder().id(courseId).build();
                studentEnrollmentService.enrollToCourse(studentDto, courseDto);
                logger.info("Student with ID {} added to course with ID {}", studentId, courseId);
            } else if (choice == 6) {
                logger.info("Please enter the student ID and course ID to remove:");
                Long studentId = userInput.getNumberAsLong();
                Long courseId = userInput.getNumberAsLong();
                StudentDto studentDto = StudentDto.builder().id(studentId).build();
                CourseDto courseDto = CourseDto.builder().id(courseId).build();
                studentEnrollmentService.unenrollFromCourse(studentDto, courseDto);
                logger.info("Student with ID {} removed from course with ID {}", studentId, courseId);
            } else {
                logger.warn("Invalid choice. Please try again.");
            }
        } catch (DAOException e) {
            logger.error("Error processing choice", e);
            throw new DomainException();
        }
    }
}
	
