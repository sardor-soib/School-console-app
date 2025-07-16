package ua.foxminded.schoolconsoleapp.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.StudentService;
import ua.foxminded.schoolconsoleapp.service.mapper.StudentMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);
    private final StudentDao studentDao;
    private final StudentMapper studentMapper;

    @Autowired
    public StudentServiceImpl(StudentDao studentDao, StudentMapper studentMapper) {
        this.studentDao = studentDao;
        this.studentMapper = studentMapper;
    }


    @Override
    public StudentDto create(StudentDto studentDto) throws DAOException {
        try {
            logger.trace("Creating student {}", studentDto.getId());
            StudentEntity student = studentMapper.toEntity(studentDto);
            return studentMapper.toDto(studentDao.create(student));
        } catch (DAOException e) {
            throw new DAOException("Error creating student", e);
        }
    }

    @Override
    public Optional<StudentDto> getByID(StudentDto studentDto) throws DAOException {
        try {
            logger.trace("Getting student {}", studentDto.getId());
            return studentDao.getByID(studentDto.getId()).map(studentMapper::toDto);
        } catch (DAOException e) {
            throw new DAOException("Error retrieving student", e);
        }
    }

    @Override
    public Optional<List<StudentDto>> findByName(StudentDto studentDto) throws DAOException {
        try {
            logger.trace("Finding student by name {} {}", studentDto.getFirstName(), studentDto.getLastName());
            return studentDao.findByName(studentDto.getFirstName(), studentDto.getLastName()).map(studentMapper::toDtoList);
        } catch (DAOException e) {
            throw new DAOException("Error finding student by name", e);
        }
    }

    @Override
    public Optional<List<StudentDto>> findByCourseName(CourseDto courseDto) throws DAOException {
        try {
            logger.trace("Finding student by course name {}", courseDto.getName());
            return studentDao.findByCourseName(courseDto.getName()).map(studentMapper::toDtoList);
        } catch (DAOException e) {
            throw new DAOException("Error finding student by course name", e);
        }
    }

    @Override
    public StudentDto update(StudentDto studentDto) throws DAOException {
        try {
            logger.trace("Updating student {}", studentDto.getId());
            StudentEntity student = studentMapper.toEntity(studentDto);
            return studentMapper.toDto(studentDao.update(student));
        } catch (DAOException e) {
            throw new DAOException("Error updating student", e);
        }
    }

    @Override
    public void delete(StudentDto studentDto) throws DAOException {
        try {
            logger.trace("Deleting student {}", studentDto.getId());
            studentDao.delete(studentMapper.toEntity(studentDto));
        } catch (DAOException e) {
            throw new DAOException("Error deleting student", e);
        }
    }

    @Override
    public Optional<List<StudentDto>> getAll() throws DAOException {
        try {
            logger.trace("Getting all students");
            return studentDao.getAll().map(studentMapper::toDtoList);
        } catch (DAOException e) {
            throw new DAOException("Error retrieving all students", e);
        }
    }
}