package ua.foxminded.schoolconsoleapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.schoolconsoleapp.dao.CourseRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.CourseService;
import ua.foxminded.schoolconsoleapp.service.mapper.CourseMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
        
    }

    @Override
    public CourseDto create(CourseDto courseDto) {
        CourseEntity course = courseMapper.toEntity(courseDto);
        return courseMapper.toDto(courseRepository.save(course));
    }

    @Override
    public Optional<CourseDto> getByID(CourseDto courseDto) {
        return courseRepository.findById(courseDto.getId()).map(courseMapper::toDto);
    }

    @Override
    public CourseDto update(CourseDto courseDto) {
        CourseEntity course = courseMapper.toEntity(courseDto);
        return courseMapper.toDto(courseRepository.save(course));
    }

    @Override
    public void delete(CourseDto courseDto) {
        courseRepository.delete(courseMapper.toEntity(courseDto));
    }

    @Override
    public Optional<List<CourseDto>> findByName(CourseDto courseDto) throws DAOException {
        try {
            return courseRepository.findByName(courseDto.getName()).map(courseMapper::toDtoList);
        } catch (SQLException e) {
            throw new DAOException("Error finding course by name", e);
        }
    }

    @Override
    public Optional<List<CourseDto>> getAll() {
        return Optional.of(courseMapper.toDtoList(courseRepository.findAll()));
    }
}