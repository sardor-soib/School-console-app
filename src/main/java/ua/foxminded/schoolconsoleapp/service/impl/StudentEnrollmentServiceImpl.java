
package ua.foxminded.schoolconsoleapp.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.schoolconsoleapp.dao.CourseRepository;
import ua.foxminded.schoolconsoleapp.dao.StudentRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.StudentEnrollmentService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.*;

@Service
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final Random random = new Random();
    Logger logger = LoggerFactory.getLogger(StudentEnrollmentServiceImpl.class);

    @Autowired
    public StudentEnrollmentServiceImpl(StudentRepository studentRepository,
                                        CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public boolean isEnrolledToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            // Safe retrieval with proper error handling
            StudentEntity student = studentRepository.findById(studentDto.getId())
                    .orElseThrow(() -> new DomainException("Student not found with ID: " + studentDto.getId()));

            CourseEntity course = courseRepository.findById(courseDto.getId())
                    .orElseThrow(() -> new DomainException("Course not found with ID: " + courseDto.getId()));

            // Check if student's courses contain the course
            return student.getCourses().stream()
                    .anyMatch(c -> c.getId() == course.getId());

        } catch (DomainException e) {
            throw e; // Re-throw domain exceptions as-is
        } catch (Exception e) {
            throw new DomainException("Error checking if student is assigned to course", e);
        }
    }

    @Override
    public void enrollToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            // Check if already assigned
            if (isEnrolledToCourse(studentDto, courseDto)) {
                logger.trace("Student {} is already assigned to course {}", studentDto.getId(), courseDto.getId());
                return;
            }

            // Get managed entities
            StudentEntity student = studentRepository.findById(studentDto.getId())
                    .orElseThrow(() -> new DomainException("Student not found"));
            CourseEntity course = courseRepository.findById(courseDto.getId())
                    .orElseThrow(() -> new DomainException("Course not found"));

            // Add course to student's courses
            student.getCourses().add(course);
            studentRepository.save(student);

            logger.trace("Student {} enrolled to course {}", studentDto.getId(), courseDto.getId());

        } catch (Exception e) {
            throw new DomainException("Failed to assign student to course", e);
        }
    }

    @Override
    public void unenrollFromCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            // Check if actually assigned
            if (!isEnrolledToCourse(studentDto, courseDto)) {
                logger.trace("Student {} is not assigned to course {}", studentDto.getId(), courseDto.getId());
                return;
            }

            // Get managed entities
            StudentEntity student = studentRepository.findById(studentDto.getId())
                    .orElseThrow(() -> new DomainException("Student not found"));
            CourseEntity course = courseRepository.findById(courseDto.getId())
                    .orElseThrow(() -> new DomainException("Course not found"));

            // Remove course from student's courses
            student.getCourses().remove(course);
            studentRepository.save(student);

            logger.trace("Student {} unenrolled from course {}", studentDto.getId(), courseDto.getId());
        } catch (Exception e) {
            throw new DomainException("Failed to unassign student from course", e);
        }
    }

    @Override
    public boolean isEnrolledToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException {
        try {
            StudentEntity student = studentRepository.findById(studentDto.getId())
                    .orElse(null);
            return student != null && student.getGroupId() == groupDto.getId();
        } catch (Exception e) {
            throw new DomainException("Error checking if student is assigned to group", e);
        }
    }

    @Override
    public void enrollToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException {
        try {
            if (isEnrolledToGroup(studentDto, groupDto)) {
                logger.trace("Student {} is already assigned to group {}", studentDto.getId(), groupDto.getId());
                return;
            }

            // Get managed entities
            StudentEntity student = studentRepository.findById(studentDto.getId())
                    .orElseThrow(() -> new DomainException("Student not found"));

            // Set group for student
            student.setGroupId(groupDto.getId());
            studentRepository.save(student);

            logger.trace("Student {} enrolled to group {}", studentDto.getId(), groupDto.getId());
        } catch (Exception e) {
            throw new DomainException("Error assigning student to group", e);
        }
    }

    @Override
    public void enrollStudentsToCourses(List<StudentDto> students, List<CourseDto> courses) throws DomainException {
        if (students == null) {
            throw new DomainException("Students is not initialized");
        }

        logger.trace("Assigning students to courses");
        CourseDto courseDto;
        try {
            for (StudentDto studentDto : students) {
                Set<CourseDto> enrolledCourses = new HashSet<>();
                int courseCount = random.nextInt(3) + 1; // Random number of courses between 1 and 3
                for (int i = 0; i < courseCount; i++) {
                    courseDto = courses.get(random.nextInt(courses.size()));
                    if (!enrolledCourses.contains(courseDto)) {
                        enrollToCourse(studentDto, courseDto);
                        enrolledCourses.add(courseDto);
                    }
                }
            }
            logger.trace("Students assigned to courses");
        } catch (DomainException e) {
            throw new DomainException("Error assigning students to courses", e);
        }
    }

    @Override
    public void enrollStudentsToGroups(List<StudentDto> students, List<GroupDto> groups) throws DomainException {
        List<StudentDto> studentsCopy = new ArrayList<>(students);
        List<GroupDto> groupsCopy = new ArrayList<>(groups);

        logger.trace("Enrolling students to groups");
        try {
            while (studentsCopy.size() > 10 && !groupsCopy.isEmpty()) {
                int limit = random.nextInt(21) + 10; // Random limit between 10 and 30
                int batchSize = Math.min(limit, studentsCopy.size());

                List<StudentDto> studentsToAssign = new ArrayList<>(studentsCopy.subList(0, batchSize));
                GroupDto groupDto = groupsCopy.get(random.nextInt(groupsCopy.size()));

                logger.trace("Enrolling {} students to group {}", studentsToAssign.size(), groupDto.getId());
                for (StudentDto studentDto : studentsToAssign) {
                    enrollToGroup(studentDto, groupDto);
                }
                studentsCopy.subList(0, batchSize).clear();
                groupsCopy.remove(groupDto);
            }
            logger.trace("Students enrolled to groups");
        } catch (DomainException e) {
            throw new DomainException("Error enrolling students to groups", e);
        }
    }
}