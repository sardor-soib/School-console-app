package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.StudentRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.service.impl.StudentServiceImpl;
import ua.foxminded.schoolconsoleapp.service.mapper.StudentMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@SpringBootTest(classes = {StudentServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @MockitoBean
    StudentRepository studentRepository;

    @MockitoBean
    StudentMapper studentMapper;

    @Autowired
    StudentServiceImpl studentService;

    private StudentEntity studentEntity;
    private StudentDto studentDto;
    private CourseDto courseDto;

    @BeforeEach
    void setUp() {
        studentEntity = new StudentEntity(1, "John", "Doe");
        studentDto = StudentDto.builder().id(1).firstName("John").lastName("Doe").build();
        courseDto = CourseDto.builder().id(1).name("Math").build();

        when(studentMapper.toEntity(any(StudentDto.class))).thenReturn(studentEntity);
        when(studentMapper.toDto(any(StudentEntity.class))).thenReturn(studentDto);
        when(studentMapper.toDtoList(anyList())).thenReturn(List.of(studentDto));
    }

    @Test
    void create_ShouldCreateAndReturnStudent() throws DAOException {
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(studentEntity);

        StudentDto result = studentService.create(studentDto);

        assertNotNull(result);
        assertEquals(studentDto.getFirstName(), result.getFirstName());
        assertEquals(studentDto.getLastName(), result.getLastName());
        verify(studentRepository).save(any(StudentEntity.class));
    }

    @Test
    void create_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        when(studentRepository.save(any(StudentEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DAOException.class, () -> studentService.create(studentDto));
    }

    @Test
    void getById_ShouldReturnStudent_WhenExists() throws DAOException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(studentEntity));

        Optional<StudentDto> result = studentService.getByID(studentDto);

        assertTrue(result.isPresent());
        assertEquals(studentDto.getFirstName(), result.get().getFirstName());
        verify(studentRepository).findById(1L);
    }

    @Test
    void getById_ShouldReturnEmpty_WhenNotExists() throws DAOException {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<StudentDto> result = studentService.getByID(studentDto);

        assertTrue(result.isEmpty());
        verify(studentRepository).findById(1L);
    }

    @Test
    void findByName_ShouldReturnStudents_WhenFound() throws DAOException {
        List<StudentEntity> students = List.of(studentEntity);
        when(studentRepository.findByName("John", "Doe")).thenReturn(students);

        Optional<List<StudentDto>> result = studentService.findByName(studentDto);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(studentDto.getFirstName(), result.get().get(0).getFirstName());
        verify(studentRepository).findByName("John", "Doe");
    }

    @Test
    void findByName_ShouldReturnEmpty_WhenNotFound() throws DAOException {
        when(studentRepository.findByName("John", "Doe")).thenReturn(new ArrayList<>());

        Optional<List<StudentDto>> result = studentService.findByName(studentDto);

        assertTrue(result.isEmpty());
        verify(studentRepository).findByName("John", "Doe");
    }

    @Test
    void findByCourseName_ShouldReturnStudents_WhenFound() throws DAOException {
        List<StudentEntity> students = List.of(studentEntity);
        when(studentRepository.findByCourseName("Math")).thenReturn(Optional.of(students));

        Optional<List<StudentDto>> result = studentService.findByCourseName(courseDto);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(studentDto.getFirstName(), result.get().get(0).getFirstName());
        verify(studentRepository).findByCourseName("Math");
    }

    @Test
    void findByCourseName_ShouldReturnEmpty_WhenNotFound() throws DAOException {
        when(studentRepository.findByCourseName("Math")).thenReturn(Optional.empty());

        Optional<List<StudentDto>> result = studentService.findByCourseName(courseDto);

        assertTrue(result.isEmpty());
        verify(studentRepository).findByCourseName("Math");
    }

    @Test
    void update_ShouldUpdateAndReturnStudent() throws DAOException {
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(studentEntity);

        StudentDto result = studentService.update(studentDto);

        assertNotNull(result);
        assertEquals(studentDto.getFirstName(), result.getFirstName());
        verify(studentRepository).save(any(StudentEntity.class));
    }

    @Test
    void update_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        when(studentRepository.save(any(StudentEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DAOException.class, () -> studentService.update(studentDto));
    }

    @Test
    void delete_ShouldDeleteStudent() throws DAOException {
        doNothing().when(studentRepository).delete(any(StudentEntity.class));

        assertDoesNotThrow(() -> studentService.delete(studentDto));
        verify(studentRepository).delete(any(StudentEntity.class));
    }

    @Test
    void delete_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        doThrow(new DAOException("Database error"))
                .when(studentRepository).delete(any(StudentEntity.class));

        assertThrows(DAOException.class, () -> studentService.delete(studentDto));
    }

    @Test
    void getAll_ShouldReturnAllStudents() throws DAOException {
        List<StudentEntity> students = List.of(studentEntity);
        when(studentRepository.findAll()).thenReturn(students);

        Optional<List<StudentDto>> result = studentService.getAll();

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(studentDto.getFirstName(), result.get().get(0).getFirstName());
        verify(studentRepository).findAll();
    }

    @Test
    void getAll_ShouldReturnEmpty_WhenNoStudents() throws DAOException {
        when(studentRepository.findAll()).thenReturn(new ArrayList<>());

        Optional<List<StudentDto>> result = studentService.getAll();

        assertTrue(result.isEmpty());
        verify(studentRepository).findAll();
    }
}