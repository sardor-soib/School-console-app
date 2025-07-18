package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.CourseRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.impl.CourseServiceImpl;
import ua.foxminded.schoolconsoleapp.service.mapper.CourseMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@SpringBootTest(classes = {CourseServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @MockitoBean
    CourseRepository courseRepository;

    @MockitoBean
    CourseMapper courseMapper;

    @Autowired
    CourseServiceImpl courseService;

    private CourseEntity courseEntity;

    private CourseDto courseDto;


    @BeforeEach
    void setUp() {
        courseEntity = new CourseEntity(1, "Math", "Math Description");
        courseDto = CourseDto.builder()
                .id(1)
                .name("Math")
                .description("Math Description")
                .build();

        when(courseMapper.toEntity(any(CourseDto.class))).thenReturn(courseEntity);
        when(courseMapper.toDto(any(CourseEntity.class))).thenReturn(courseDto);
        when(courseMapper.toDtoList(anyList())).thenReturn(List.of(courseDto));
    }

    @Test
    void create_ShouldCreateAndReturnCourse() throws DAOException {
        when(courseRepository.save(any(CourseEntity.class))).thenReturn(courseEntity);

        CourseDto result = courseService.create(courseDto);

        assertNotNull(result);
        assertEquals(courseDto.getName(), result.getName());
        assertEquals(courseDto.getDescription(), result.getDescription());
        verify(courseRepository).save(any(CourseEntity.class));
    }

    @Test
    void create_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        when(courseRepository.save(any(CourseEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DAOException.class, () -> courseService.create(courseDto));
    }

    @Test
    void getById_ShouldReturnCourse_WhenExists() throws DAOException {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(courseEntity));

        Optional<CourseDto> result = courseService.getByID(courseDto);

        assertTrue(result.isPresent());
        assertEquals(courseDto.getName(), result.get().getName());
        assertEquals(courseDto.getDescription(), result.get().getDescription());
        verify(courseRepository).findById(1L);
    }

    @Test
    void getById_ShouldReturnEmpty_WhenNotExists() throws DAOException {
        when(courseRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<CourseDto> result = courseService.getByID(courseDto);

        assertTrue(result.isEmpty());
        verify(courseRepository).findById(1L);
    }

    @Test
    void findByName_ShouldReturnCourse_WhenExists() throws DAOException, SQLException {
        when(courseRepository.findByName("Math")).thenReturn(Optional.of(List.of(courseEntity)));

        Optional<List<CourseDto>> result = courseService.findByName(courseDto);

        assertTrue(result.isPresent());
        assertEquals(courseDto.getName(), result.get().get(0).getName());
        assertEquals(courseDto.getDescription(), result.get().get(0).getDescription());
        verify(courseRepository).findByName("Math");
    }

    @Test
    void findByName_ShouldReturnEmpty_WhenNotExists() throws DAOException, SQLException {
        when(courseRepository.findByName("Math")).thenReturn(Optional.empty());

        Optional<List<CourseDto>> result = courseService.findByName(courseDto);

        assertTrue(result.isEmpty());
        verify(courseRepository).findByName("Math");
    }

    @Test
    void update_ShouldUpdateAndReturnCourse() throws DAOException {
        when(courseRepository.save(any(CourseEntity.class))).thenReturn(courseEntity);

        CourseDto result = courseService.update(courseDto);

        assertNotNull(result);
        assertEquals(courseDto.getName(), result.getName());
        assertEquals(courseDto.getDescription(), result.getDescription());
        verify(courseRepository).save(any(CourseEntity.class));
    }

    @Test
    void update_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        when(courseRepository.save(any(CourseEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DAOException.class, () -> courseService.update(courseDto));
    }

    @Test
    void delete_ShouldDeleteCourse() throws DAOException {
        doNothing().when(courseRepository).delete(any(CourseEntity.class));

        assertDoesNotThrow(() -> courseService.delete(courseDto));
        verify(courseRepository).delete(any(CourseEntity.class));
    }

    @Test
    void delete_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        doThrow(new DAOException("Database error"))
                .when(courseRepository).delete(any(CourseEntity.class));

        assertThrows(DAOException.class, () -> courseService.delete(courseDto));
    }

    @Test
    void getAll_ShouldReturnAllCourses() throws DAOException {
        List<CourseEntity> courses = List.of(courseEntity);
        when(courseRepository.findAll()).thenReturn(courses);

        Optional<List<CourseDto>> result = courseService.getAll();

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(courseDto.getName(), result.get().get(0).getName());
        assertEquals(courseDto.getDescription(), result.get().get(0).getDescription());
        verify(courseRepository).findAll();
    }

    @Test
    void getAll_ShouldReturnEmpty_WhenNoCourses() throws DAOException {
        when(courseRepository.findAll()).thenReturn(new ArrayList<>());

        Optional<List<CourseDto>> result = courseService.getAll();

        assertTrue(result.isEmpty());
        verify(courseRepository).findAll();
    }
}