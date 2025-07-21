package ua.foxminded.schoolconsoleapp.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.CourseRepository;
import ua.foxminded.schoolconsoleapp.dao.StudentRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.StudentEnrollmentService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

@Service
@Transactional
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentEnrollmentServiceImpl.class);
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final Random random = new Random();

    @Autowired
    public StudentEnrollmentServiceImpl(StudentRepository studentRepository,
                                        CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public boolean isEnrolledToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            logger.trace("Checking if student {} is assigned to course {}", studentDto.id(), courseDto.getId());
            return studentRepository.findById(studentDto.id())
                    .map(entity -> entity.getCourses().stream()
                            .anyMatch(course -> course.getId().equals(courseDto.getId())))
                    .orElse(false);
        } catch (Exception e) {
            throw new DomainException("Error checking if student is assigned to course", e);
        }
    }

    @Override
    public void enrollToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            if (isEnrolledToCourse(studentDto, courseDto)) {
                logger.trace("Student {} is already assigned to course {}", studentDto.id(), courseDto.getId());
                return;
            }

            StudentEntity student = studentRepository.findById(studentDto.id())
                    .orElseThrow(() -> new DomainException("Student not found"));
            CourseEntity course = courseRepository.findById(courseDto.getId())
                    .orElseThrow(() -> new DomainException("Course not found"));

            student.getCourses().add(course);
            studentRepository.save(student);

            logger.trace("Student {} enrolled to course {}", studentDto.id(), courseDto.getId());
        } catch (Exception e) {
            throw new DomainException("Failed to assign student to course", e);
        }
    }

    @Override
    public void unenrollFromCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            if (!isEnrolledToCourse(studentDto, courseDto)) {
                logger.trace("Student {} is not assigned to course {}", studentDto.id(), courseDto.getId());
                return;
            }

            StudentEntity student = studentRepository.findById(studentDto.id())
                    .orElseThrow(() -> new DomainException("Student not found"));
            CourseEntity course = courseRepository.findById(courseDto.getId())
                    .orElseThrow(() -> new DomainException("Course not found"));

            student.getCourses().remove(course);
            studentRepository.save(student);

            logger.trace("Student {} unenrolled from course {}", studentDto.id(), courseDto.getId());
        } catch (Exception e) {
            throw new DomainException("Failed to unassign student from course", e);
        }
    }

    @Override
    public boolean isEnrolledToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException {
        try {
            logger.trace("Checking if student {} is assigned to group {}", studentDto.id(), groupDto.id());
            return studentRepository.findById(studentDto.id())
                    .map(student -> Objects.equals(student.getGroupId(), groupDto.id()))
                    .orElse(false);
        } catch (Exception e) {
            throw new DomainException("Error checking if student is assigned to group", e);
        }
    }

    @Override
    public void enrollToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException {
        try {
            if (isEnrolledToGroup(studentDto, groupDto)) {
                logger.trace("Student {} is already assigned to group {}", studentDto.id(), groupDto.id());
                return;
            }

            StudentEntity student = studentRepository.findById(studentDto.id())
                    .orElseThrow(() -> new DomainException("Student not found"));

            student.setGroupId(groupDto.id());
            studentRepository.save(student);

            logger.trace("Student {} enrolled to group {}", studentDto.id(), groupDto.id());
        } catch (Exception e) {
            throw new DomainException("Error assigning student to group", e);
        }
    }

    @Override
    public void enrollStudentsToCourses(List<StudentDto> students, List<CourseDto> courses) throws DomainException {
        if (students == null) {
            throw new DomainException("Students is not initialized");
        }

        try {
            for (StudentDto studentDto : students) {
                Set<CourseDto> enrolledCourses = new HashSet<>();
                int courseCount = random.nextInt(3) + 1; // Random number of courses between 1 and 3
                for (int i = 0; i < courseCount; i++) {
                    CourseDto courseDto = courses.get(random.nextInt(courses.size()));
                    if (!enrolledCourses.contains(courseDto)) {
                        enrollToCourse(studentDto, courseDto);
                        enrolledCourses.add(courseDto);
                    }
                }
            }
            logger.trace("Students assigned to courses");
        } catch (Exception e) {
            throw new DomainException("Error assigning students to courses", e);
        }
    }

    @Override
    public void enrollStudentsToGroups(List<StudentDto> students, List<GroupDto> groups) throws DomainException {
        List<StudentDto> studentsCopy = new ArrayList<>(students);
        List<GroupDto> groupsCopy = new ArrayList<>(groups);

        try {
            while (studentsCopy.size() > 10 && !groupsCopy.isEmpty()) {
                int limit = random.nextInt(21) + 10; // Random limit between 10 and 30
                int batchSize = Math.min(limit, studentsCopy.size());

                List<StudentDto> studentsToAssign = new ArrayList<>(studentsCopy.subList(0, batchSize));
                GroupDto groupDto = groupsCopy.get(random.nextInt(groupsCopy.size()));

                logger.trace("Enrolling {} students to group {}", studentsToAssign.size(), groupDto.id());
                for (StudentDto studentDto : studentsToAssign) {
                    enrollToGroup(studentDto, groupDto);
                }
                studentsCopy.subList(0, batchSize).clear();
                groupsCopy.remove(groupDto);
            }
            logger.trace("Students enrolled to groups");
        } catch (Exception e) {
            throw new DomainException("Error enrolling students to groups", e);
        }
    }
}