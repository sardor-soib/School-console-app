package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.mapper.StudentMapper;
import ua.foxminded.schoolconsoleapp.service.impl.StudentServiceImpl;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@SpringBootTest(classes = {StudentServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @MockitoBean
    StudentDao studentDao;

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
        when(studentDao.create(any(StudentEntity.class))).thenReturn(studentEntity);

        StudentDto result = studentService.create(studentDto);

        assertNotNull(result);
        assertEquals(studentDto.getFirstName(), result.getFirstName());
        assertEquals(studentDto.getLastName(), result.getLastName());
        verify(studentDao).create(any(StudentEntity.class));
    }

    @Test
    void create_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        when(studentDao.create(any(StudentEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DAOException.class, () -> studentService.create(studentDto));
    }

    @Test
    void getById_ShouldReturnStudent_WhenExists() throws DAOException {
        when(studentDao.getByID(1)).thenReturn(Optional.of(studentEntity));

        Optional<StudentDto> result = studentService.getByID(studentDto);

        assertTrue(result.isPresent());
        assertEquals(studentDto.getFirstName(), result.get().getFirstName());
        verify(studentDao).getByID(1);
    }

    @Test
    void getById_ShouldReturnEmpty_WhenNotExists() throws DAOException {
        when(studentDao.getByID(1)).thenReturn(Optional.empty());

        Optional<StudentDto> result = studentService.getByID(studentDto);

        assertTrue(result.isEmpty());
        verify(studentDao).getByID(1);
    }

    @Test
    void findByName_ShouldReturnStudents_WhenFound() throws DAOException {
        List<StudentEntity> students = List.of(studentEntity);
        when(studentDao.findByName("John", "Doe")).thenReturn(Optional.of(students));

        Optional<List<StudentDto>> result = studentService.findByName(studentDto);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(studentDto.getFirstName(), result.get().get(0).getFirstName());
        verify(studentDao).findByName("John", "Doe");
    }

    @Test
    void findByName_ShouldReturnEmpty_WhenNotFound() throws DAOException {
        when(studentDao.findByName("John", "Doe")).thenReturn(Optional.empty());

        Optional<List<StudentDto>> result = studentService.findByName(studentDto);

        assertTrue(result.isEmpty());
        verify(studentDao).findByName("John", "Doe");
    }

    @Test
    void findByCourseName_ShouldReturnStudents_WhenFound() throws DAOException {
        List<StudentEntity> students = List.of(studentEntity);
        when(studentDao.findByCourseName("Math")).thenReturn(Optional.of(students));

        Optional<List<StudentDto>> result = studentService.findByCourseName(courseDto);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(studentDto.getFirstName(), result.get().get(0).getFirstName());
        verify(studentDao).findByCourseName("Math");
    }

    @Test
    void findByCourseName_ShouldReturnEmpty_WhenNotFound() throws DAOException {
        when(studentDao.findByCourseName("Math")).thenReturn(Optional.empty());

        Optional<List<StudentDto>> result = studentService.findByCourseName(courseDto);

        assertTrue(result.isEmpty());
        verify(studentDao).findByCourseName("Math");
    }

    @Test
    void update_ShouldUpdateAndReturnStudent() throws DAOException {
        when(studentDao.update(any(StudentEntity.class))).thenReturn(studentEntity);

        StudentDto result = studentService.update(studentDto);

        assertNotNull(result);
        assertEquals(studentDto.getFirstName(), result.getFirstName());
        verify(studentDao).update(any(StudentEntity.class));
    }

    @Test
    void update_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        when(studentDao.update(any(StudentEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DAOException.class, () -> studentService.update(studentDto));
    }

    @Test
    void delete_ShouldDeleteStudent() throws DAOException {
        doNothing().when(studentDao).delete(any(StudentEntity.class));

        assertDoesNotThrow(() -> studentService.delete(studentDto));
        verify(studentDao).delete(any(StudentEntity.class));
    }

    @Test
    void delete_ShouldThrowDAOException_WhenDaoFails() throws DAOException {
        doThrow(new DAOException("Database error"))
                .when(studentDao).delete(any(StudentEntity.class));

        assertThrows(DAOException.class, () -> studentService.delete(studentDto));
    }

    @Test
    void getAll_ShouldReturnAllStudents() throws DAOException {
        List<StudentEntity> students = List.of(studentEntity);
        when(studentDao.getAll()).thenReturn(Optional.of(students));

        Optional<List<StudentDto>> result = studentService.getAll();

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(studentDto.getFirstName(), result.get().get(0).getFirstName());
        verify(studentDao).getAll();
    }

    @Test
    void getAll_ShouldReturnEmpty_WhenNoStudents() throws DAOException {
        when(studentDao.getAll()).thenReturn(Optional.empty());

        Optional<List<StudentDto>> result = studentService.getAll();

        assertTrue(result.isEmpty());
        verify(studentDao).getAll();
    }
}