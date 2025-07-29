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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.anyList;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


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
        courseEntity = new CourseEntity(1L, "Math", "Math Description");
        courseDto = CourseDto.builder()
                .id(1L)
                .name("Math")
                .description("Math Description")
                .build();

        when(courseMapper.toEntity(any(CourseDto.class))).thenReturn(courseEntity);
        when(courseMapper.toDto(any(CourseEntity.class))).thenReturn(courseDto);
        when(courseMapper.toDtoList(anyList())).thenReturn(List.of(courseDto));
    }

    @Test
    void save_ShouldSaveAndReturnCourse() {
        when(courseRepository.save(any(CourseEntity.class))).thenReturn(courseEntity);

        CourseDto result = courseService.save(courseDto);

        assertNotNull(result);
        assertEquals(courseDto.getName(), result.getName());
        assertEquals(courseDto.getDescription(), result.getDescription());
        verify(courseRepository).save(any(CourseEntity.class));
    }

    @Test
    void getById_ShouldReturnCourse_WhenExists() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(courseEntity));

        Optional<CourseDto> result = courseService.getByID(courseDto);

        assertTrue(result.isPresent());
        assertEquals(courseDto.getName(), result.get().getName());
        assertEquals(courseDto.getDescription(), result.get().getDescription());
        verify(courseRepository).findById(1L);
    }

    @Test
    void getById_ShouldReturnEmpty_WhenNotExists() {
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
    void delete_ShouldDeleteCourse() {
        doNothing().when(courseRepository).delete(any(CourseEntity.class));

        assertDoesNotThrow(() -> courseService.delete(courseDto));
        verify(courseRepository).delete(any(CourseEntity.class));
    }

    @Test
    void getAll_ShouldReturnAllCourses() {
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
    void getAll_ShouldReturnEmpty_WhenNoCourses() {
        when(courseRepository.findAll()).thenReturn(new ArrayList<>());
        when(courseMapper.toDtoList(anyList())).thenReturn(new ArrayList<>());

        Optional<List<CourseDto>> result = courseService.getAll();

        assertTrue(result.isPresent());
        assertTrue(result.get().isEmpty());
        verify(courseRepository).findAll();
        verify(courseMapper).toDtoList(anyList());
    }

}