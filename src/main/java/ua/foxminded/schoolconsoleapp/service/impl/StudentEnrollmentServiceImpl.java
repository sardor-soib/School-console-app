package ua.foxminded.schoolconsoleapp.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.StudentEnrollmentService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.mapper.CourseMapper;
import ua.foxminded.schoolconsoleapp.service.mapper.GroupMapper;
import ua.foxminded.schoolconsoleapp.service.mapper.StudentMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.*;

@Service
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private final StudentDao studentDao;
    private final StudentCourseDao studentCourseDao;

    private final StudentMapper studentMapper;
    private final CourseMapper courseMapper;
    private final GroupMapper groupMapper;
    private final Random random = new Random();
    Logger logger = LoggerFactory.getLogger(StudentEnrollmentServiceImpl.class);


    @Autowired
    public StudentEnrollmentServiceImpl(StudentDao studentDao, StudentCourseDao studentCourseDao, StudentMapper studentMapper, CourseMapper courseMapper, GroupMapper groupMapper) {
        this.studentDao = studentDao;
        this.studentCourseDao = studentCourseDao;
        this.studentMapper = studentMapper;
        this.courseMapper = courseMapper;
        this.groupMapper = groupMapper;
    }

    @Override
    public void enrollToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            // Check if already assigned
            if (isEnrolledToCourse(studentDto, courseDto)) {
                logger.trace("Student {} is already assigned to course {}", studentDto.getId(), courseDto.getId());
                return;
            }
            studentCourseDao.assignToCourse(studentMapper.toEntity(studentDto), courseMapper.toEntity(courseDto));
            logger.trace("Student {} enrolled to course {}", studentDto.getId(), courseDto.getId());

        } catch (DAOException e) {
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
            studentCourseDao.removeFromCourse(studentMapper.toEntity(studentDto), courseMapper.toEntity(courseDto));
            logger.trace("Student {} unenrolled from course {}", studentDto.getId(), courseDto.getId());
        } catch (DAOException e) {
            throw new DomainException("Failed to unassign student from course", e);
        }
    }

    @Override
    public void enrollToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException {
        try {
            if (isEnrolledToGroup(studentDto, groupDto)) {
                logger.trace("Student {} is already assigned to group {}", studentDto.getId(), groupDto.getId());
            }
            studentDao.assignToGroup(studentMapper.toEntity(studentDto), groupMapper.toEntity(groupDto));
            logger.trace("Student {} enrolled to group {}", studentDto.getId(), groupDto.getId());
        } catch (DAOException e) {
            throw new DomainException("Error assigning student to group", e);
        }
    }

    @Override
    public boolean isEnrolledToCourse(StudentDto studentDto, CourseDto courseDto) throws DomainException {
        try {
            return studentCourseDao.isAssignedToCourse(studentMapper.toEntity(studentDto), courseMapper.toEntity(courseDto));
        } catch (DAOException e) {
            throw new DomainException("Error checking if student is assigned to course", e);
        }
    }

    @Override
    public boolean isEnrolledToGroup(StudentDto studentDto, GroupDto groupDto) throws DomainException {
        try {
            return studentDao.isAssignedToGroup(studentMapper.toEntity(studentDto), groupMapper.toEntity(groupDto));
        } catch (DAOException e) {
            throw new DomainException("Error checking if student is assigned to group", e);
        }
    }

    public void enrollStudentsToCourses(List<StudentDto> students, List<CourseDto> courses) throws DomainException {

        if (students == null) {
            throw new DomainException("Students is not initialized");
        }

        logger.trace("Assigning students to courses");
        CourseDto courseDto;
        try {
            for (StudentDto studentDto : students) {
                Set<CourseDto> enrolledCourses = new HashSet<>();
                int courseCount = random.nextInt(3) + 1; // Random number of courses between 1 and 6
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
            logger.error("Error assigning students to courses", e);
            throw new DomainException();
        }
    }

    public void enrollStudentsToGroups(List<StudentDto> students, List<GroupDto> groups) throws DomainException {

        List<StudentDto> studentsCopy = new ArrayList<>(students);
        List<GroupDto> groupsCopy = new ArrayList<>(groups);

        logger.trace("Enrolling students to groups");
        try {
            while (studentsCopy.size() > 10 && !groupsCopy.isEmpty()) {
                int limit = random.nextInt(21) + 10; // Random limit between 10 and 30
                int batchSize = Math.min(limit, studentsCopy.size());

                List<StudentDto> studentsToAssign = new ArrayList<>(students.subList(0, batchSize));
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
            logger.error("Error enrolled students to groups", e);
            throw new DomainException();
        }
    }
}
