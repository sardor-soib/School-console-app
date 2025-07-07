package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.Student;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.StudentDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentServiceImpl implements StudentService {

    private final StudentDao studentDao;
    private final StudentCourseDao studentCourseDao;

    public StudentServiceImpl(StudentDao studentDao, StudentCourseDao studentCourseDao) {
        this.studentDao = studentDao;
        this.studentCourseDao = studentCourseDao;
    }

    public Student getStudentEntity() {
        return new Student();
    }

    @Override
    public StudentDto create(StudentDto studentDto) throws DAOException {
        try {
            return convertToDto(studentDao.create(studentDto.getFirstName(), studentDto.getLastName()));
        }catch (DAOException e) {
            throw new DAOException("Error creating student", e);
        }
    }

    @Override
    public Optional<StudentDto> getByID(StudentDto studentDto) throws DAOException {
        try {
            return studentDao.getByID(studentDto.getId()).map(this::convertToDto);
        }catch (DAOException e) {
            throw new DAOException("Error retrieving student", e);
        }
    }

    @Override
    public Optional<List<StudentDto>> findByName(StudentDto studentDto) throws DAOException {
        try {
            return studentDao.findByName(studentDto.getFirstName(), studentDto.getLastName()).map(this::convertToDtoList);
        }catch (DAOException e) {
            throw new DAOException("Error finding student by name", e);
        }
    }

    @Override
    public Optional<List<StudentDto>> findByCourseName(CourseDto courseDto) throws DAOException {
        try {
            return studentDao.findByCourseName(courseDto.getName()).map(this::convertToDtoList);
        }catch (DAOException e) {
            throw new DAOException("Error finding student by course name", e);
        }
    }

    @Override
    public StudentDto update(StudentDto studentDto) throws DAOException {
        try {
            return convertToDto(
                    studentDao.update(
                            studentDto.getId(),
                            studentDto.getFirstName(),
                            studentDto.getLastName()));
        }catch (DAOException e) {
            throw new DAOException("Error updating student", e);
        }
    }

    @Override
    public void assignToGroup(StudentDto studentDto, GroupDto groupDto) throws DAOException {
        try {
            studentDao.assignToGroup(studentDto.getId(), groupDto.getId());
        }catch (DAOException e) {
            throw new DAOException("Error assigning student to group", e);
        }
    }

    @Override
    public void delete(StudentDto studentDto) throws DAOException {
        try {
            studentDao.delete(studentDto.getId());
        }catch (DAOException e) {
            throw new DAOException("Error deleting student", e);
        }
    }

    @Override
    public Optional<List<StudentDto>> getAll() throws DAOException {
        try {
            return studentDao.getAll().map(this::convertToDtoList);
        }catch (DAOException e) {
            throw new DAOException("Error retrieving all students", e);
        }
    }
    @Override
    public boolean isAssignedToCourse(StudentDto studentDto, CourseDto courseDto) throws DAOException {
        try {
            return studentCourseDao.isAssignedToCourse(studentDto.getId(), courseDto.getId());
        }catch (DAOException e) {
            throw new DAOException("Error checking if student is assigned to course", e);
        }
    }
    @Override
    public void assignToCourse(StudentDto studentDto, CourseDto courseDto) throws DAOException {
        try {
            studentCourseDao.assignToCourse(studentDto.getId(), courseDto.getId());
        }catch (DAOException e) {
            throw new DAOException("Error assigning student to course", e);
        }
    }
    @Override
    public void unassignFromCourse(StudentDto studentDto, CourseDto courseDto) throws DAOException {
        try {
            studentCourseDao.removeFromCourse(studentDto.getId(), courseDto.getId());
        }catch (DAOException e) {
            throw new DAOException("Error unassigning student from course", e);
        }
    }

    private StudentDto convertToDto(Student entity) {
        return new StudentDto(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getGroupId()
        );
    }

    private List<StudentDto> convertToDtoList(List<Student> entities) {
        return entities.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}