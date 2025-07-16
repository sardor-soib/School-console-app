package ua.foxminded.schoolconsoleapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.schoolconsoleapp.dao.CourseDao;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.CourseService;
import ua.foxminded.schoolconsoleapp.service.mapper.CourseMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseDao courseDao;
    private final CourseMapper courseMapper;

    @Autowired
    public CourseServiceImpl(CourseDao courseDao, CourseMapper courseMapper) {
        this.courseDao = courseDao;
        this.courseMapper = courseMapper;
    }

    @Override
    public CourseDto create(CourseDto courseDto) throws DAOException {
        try {
            CourseEntity course = courseMapper.toEntity(courseDto);
            return courseMapper.toDto(courseDao.create(course));
        } catch (DAOException e) {
            throw new DAOException("Error creating course", e);
        }
    }

    @Override
    public Optional<CourseDto> getByID(CourseDto courseDto) throws DAOException {
        try {
            return courseDao.getByID(courseDto.getId()).map(courseMapper::toDto);
        } catch (DAOException e) {
            throw new DAOException("Error retrieving course", e);
        }
    }

    @Override
    public CourseDto update(CourseDto courseDto) throws DAOException {
        try {
            CourseEntity course = courseMapper.toEntity(courseDto);
            return courseMapper.toDto(courseDao.update(course));
        } catch (DAOException e) {
            throw new DAOException("Error updating course", e);
        }
    }

    @Override
    public void delete(CourseDto courseDto) throws DAOException {
        try {
            courseDao.delete(courseMapper.toEntity(courseDto));
        } catch (DAOException e) {
            throw new DAOException("Error deleting course", e);
        }
    }

    @Override
    public Optional<List<CourseDto>> findByName(CourseDto courseDto) throws DAOException {
        try {
            return courseDao.findByName(courseDto.getName()).map(courseMapper::toDtoList);
        } catch (DAOException e) {
            throw new DAOException("Error finding course by name", e);
        }
    }

    @Override
    public Optional<List<CourseDto>> getAll() throws DAOException {
        try {
            return courseDao.getAll().map(courseMapper::toDtoList);
        } catch (DAOException e) {
            throw new DAOException("Error retrieving all courses", e);
        }
    }
}