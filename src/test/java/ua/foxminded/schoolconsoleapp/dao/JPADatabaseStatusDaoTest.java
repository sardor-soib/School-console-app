package ua.foxminded.schoolconsoleapp.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.jpa.JPADatabaseStatusDao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = {JPADatabaseStatusDao.class}))
@Sql(scripts = "/sql/create_tables.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
class JPADatabaseStatusDaoTest {

    @Autowired
    private EntityManager entityManager;

    private DatabaseStatusDao databaseStatusDao;

    @Test
    void isDataExists_WhenAllTablesExist_ShouldReturnTrue() throws DAOException {
        // Arrange
        EntityManager mockEm = mock(EntityManager.class);
        Query mockQuery = mock(Query.class);
        when(mockEm.createNativeQuery(anyString())).thenReturn(mockQuery);
        when(mockQuery.setParameter(anyInt(), anyString())).thenReturn(mockQuery);
        when(mockQuery.getSingleResult()).thenReturn(true);

        databaseStatusDao = new JPADatabaseStatusDao(mockEm);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertTrue(result);
    }

    @Test
    void isDataExists_WhenOneTableMissing_ShouldReturnFalse() throws DAOException {
        // Arrange
        EntityManager mockEm = mock(EntityManager.class);
        Query mockQuery = mock(Query.class);
        when(mockEm.createNativeQuery(anyString())).thenReturn(mockQuery);
        when(mockQuery.setParameter(anyInt(), anyString())).thenReturn(mockQuery);

        // First call returns true, second returns false (simulating missing table)
        when(mockQuery.getSingleResult())
                .thenReturn(true)  // for "groups"
                .thenReturn(false) // for "students"
                .thenReturn(true); // for "courses"

        databaseStatusDao = new JPADatabaseStatusDao(mockEm);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertFalse(result);
    }

    @Test
    void isDataExists_WhenQueryReturnsNull_ShouldReturnFalse() throws DAOException {
        // Arrange
        EntityManager mockEm = mock(EntityManager.class);
        Query mockQuery = mock(Query.class);
        when(mockEm.createNativeQuery(anyString())).thenReturn(mockQuery);
        when(mockQuery.setParameter(anyInt(), anyString())).thenReturn(mockQuery);
        when(mockQuery.getSingleResult()).thenReturn(null);

        databaseStatusDao = new JPADatabaseStatusDao(mockEm);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertFalse(result);
    }

    @Test
    void isDataExists_WhenDatabaseError_ShouldThrowDAOException() {
        // Arrange
        EntityManager mockEm = mock(EntityManager.class);
        Query mockQuery = mock(Query.class);
        when(mockEm.createNativeQuery(anyString())).thenReturn(mockQuery);
        when(mockQuery.setParameter(anyInt(), anyString())).thenReturn(mockQuery);
        when(mockQuery.getSingleResult()).thenThrow(new RuntimeException("Database connection error"));

        databaseStatusDao = new JPADatabaseStatusDao(mockEm);

        // Act & Assert
        assertThrows(DAOException.class, () -> databaseStatusDao.isDataExists());
    }

    @Test
    void isDataExists_WhenNoTables_ShouldReturnFalse() throws DAOException {
        // Arrange
        EntityManager mockEm = mock(EntityManager.class);
        Query mockQuery = mock(Query.class);
        when(mockEm.createNativeQuery(anyString())).thenReturn(mockQuery);
        when(mockQuery.setParameter(anyInt(), anyString())).thenReturn(mockQuery);
        when(mockQuery.getSingleResult()).thenReturn(false);

        databaseStatusDao = new JPADatabaseStatusDao(mockEm);

        // Act
        boolean result = databaseStatusDao.isDataExists();

        // Assert
        assertFalse(result);
    }
}