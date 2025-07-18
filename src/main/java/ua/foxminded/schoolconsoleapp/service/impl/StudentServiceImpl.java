package ua.foxminded.schoolconsoleapp.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.dao.StudentRepository;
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
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public StudentDto create(StudentDto studentDto) throws DAOException {
        logger.trace("Creating student {}", studentDto.getId());
        StudentEntity student = studentMapper.toEntity(studentDto);
        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    public Optional<StudentDto> getByID(StudentDto studentDto) throws DAOException {
        logger.trace("Getting student {}", studentDto.getId());
        return studentRepository.findById(studentDto.getId()).map(studentMapper::toDto);
    }

    @Override
    public Optional<List<StudentDto>> findByName(StudentDto studentDto) throws DAOException {
        logger.trace("Finding student by name {} {}", studentDto.getFirstName(), studentDto.getLastName());
        return Optional
                .of(studentMapper
                        .toDtoList(studentRepository
                                .findByName(studentDto.getFirstName(), studentDto.getLastName())));
    }

    @Override
    public Optional<List<StudentDto>> findByCourseName(CourseDto courseDto) throws DAOException {
        logger.trace("Finding student by course name {}", courseDto.getName());
        return studentRepository.findByCourseName(courseDto.getName()).map(studentMapper::toDtoList);
    }

    @Override
    public StudentDto update(StudentDto studentDto) throws DAOException {
        logger.trace("Updating student {}", studentDto.getId());
        StudentEntity student = studentMapper.toEntity(studentDto);
        return studentMapper.toDto(studentRepository.save(student));
    }

    @Override
    public void delete(StudentDto studentDto) throws DAOException {
        logger.trace("Deleting student {}", studentDto.getId());
        studentRepository.delete(studentMapper.toEntity(studentDto));
    }

    @Override
    public Optional<List<StudentDto>> getAll() throws DAOException {
        logger.trace("Getting all students");
        return Optional.of(studentMapper.toDtoList(studentRepository.findAll()));
    }
}