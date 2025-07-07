package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.Course;
import ua.foxminded.schoolconsoleapp.dao.CourseDao;
import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;

import java.util.List;
import java.util.Optional;

public class CourseServiceImpl implements CourseService {

    private final CourseDao courseDao;

    public CourseServiceImpl(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    public Course getCourseEntity() {
        return new Course();
    }

    @Override
    public Course create(CourseDto courseDto) throws DAOException {
        try {
            return courseDao.create(courseDto.getName(), courseDto.getDescription());
        }catch (DAOException e) {
            throw new DAOException("Error creating course", e);
        }
    }

    @Override
    public Optional<Course> getByID(CourseDto courseDto) throws DAOException {
        try {
            return courseDao.getByID(courseDto.getId());
        }catch (DAOException e) {
            throw new DAOException("Error retrieving course", e);
        }
    }

    @Override
    public Course update(CourseDto courseDto) throws DAOException {
        try {
            return courseDao.update(courseDto.getId(), courseDto.getName(), courseDto.getDescription());
        }catch (DAOException e) {
            throw new DAOException("Error updating course", e);
        }
    }

    @Override
    public void delete(CourseDto courseDto) throws DAOException {
       try {
           courseDao.delete(courseDto.getId());
       }catch (DAOException e) {
           throw new DAOException("Error deleting course", e);
       }
    }

    @Override
    public Optional<Course> findByName(CourseDto courseDto) throws DAOException {
        try {
            return courseDao.findByName(courseDto.getName());
        }catch (DAOException e) {
            throw new DAOException("Error finding course by name", e);
        }
    }

    @Override
    public Optional<List<Course>> getAll() throws DAOException {
        try {
            return courseDao.getAll();
        }catch (DAOException e) {
            throw new DAOException("Error retrieving all courses", e);
        }
    }
}