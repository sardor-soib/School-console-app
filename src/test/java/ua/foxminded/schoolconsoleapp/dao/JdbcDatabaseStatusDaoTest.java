package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.TestcontainersConfiguration;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class JdbcDatabaseStatusDaoTest {

    @Autowired
    DatabaseStatusDao databaseStatusDao;

    @MockitoBean
    JdbcTemplate jdbcTemplate;

    @Test
    void isDataExists_WhenAllTablesExist_ShouldReturnTrue() throws DAOException {
        // Arrange
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), any(String.class)))
                .thenReturn(true);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertTrue(result);
    }

    @Test
    void isDataExists_WhenOneTableMissing_ShouldReturnFalse() throws DAOException {
        // Arrange
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), eq("groups")))
                .thenReturn(true);
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), eq("students")))
                .thenReturn(false);
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), eq("courses")))
                .thenReturn(true);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertFalse(result);
    }

    @Test
    void isDataExists_WhenQueryReturnsNull_ShouldReturnFalse() throws DAOException {
        // Arrange
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), any(String.class)))
                .thenReturn(null);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertFalse(result);
    }

    @Test
    void isDataExists_WhenDatabaseError_ShouldThrowDAOException() {
        // Arrange
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), any(String.class)))
                .thenThrow(new RuntimeException("Database connection error"));

        // Act & Assert
        assertThrows(DAOException.class, () -> databaseStatusDao.isDataExists());
    }

    @Test
    void isDataExists_WhenNoTables_ShouldReturnFalse() throws DAOException {
        // Arrange
        when(jdbcTemplate.queryForObject(any(String.class), eq(Boolean.class), any(String.class)))
                .thenReturn(false);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertFalse(result);
    }
}