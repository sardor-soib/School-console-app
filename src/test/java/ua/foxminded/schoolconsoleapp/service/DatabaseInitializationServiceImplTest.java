package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.impl.DatabaseInitializationServiceImpl;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DatabaseInitializationServiceImplTest {

    @Mock
    DataSource dataSource;

    DatabaseInitializationServiceImpl databaseInitializationService;

    @BeforeEach
    void setUp() {
        databaseInitializationService = new DatabaseInitializationServiceImpl(dataSource);
    }

    @Test
    void generateData_ShouldSuccessfullyInitializeDatabase() throws SQLException {
        // Arrange
        Connection mockConnection = mock(Connection.class);
        PreparedStatement mockStatement = mock(PreparedStatement.class);
        when(dataSource.getConnection()).thenReturn(mockConnection);
        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockStatement.execute(anyString())).thenReturn(true);

        // Act
        assertDoesNotThrow(() -> databaseInitializationService.generateData());

        // Assert
        verify(dataSource).getConnection();
        verify(mockConnection).createStatement();
        verify(mockStatement, atLeastOnce()).execute(anyString());
    }


    @Test
    void generateData_WhenTablesExist_ShouldSkipInitialization() throws Exception {
        // Arrange
        Connection mockConnection = mock(Connection.class);
        PreparedStatement mockStatement = mock(PreparedStatement.class);
        when(dataSource.getConnection()).thenReturn(mockConnection);
        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockStatement.execute(anyString())).thenThrow(
                new SQLException("relation already exists")
        );

        // Act & Assert
        assertDoesNotThrow(() -> databaseInitializationService.generateData());

        // Verify
        verify(dataSource).getConnection();
        verify(mockConnection).createStatement();
        verify(mockStatement, atLeastOnce()).execute(anyString());
    }


    @Test
    void generateData_WhenUnexpectedError_ShouldThrowDomainException() throws Exception {
        // Arrange
        when(dataSource.getConnection())
                .thenThrow(new SQLException("Database error"));

        // Act & Assert
        DomainException exception = assertThrows(DomainException.class,
                () -> databaseInitializationService.generateData());
        assertEquals("Failed to generate data", exception.getMessage());
        assertNotNull(exception.getCause());
        assertEquals("Failed to execute database script", exception.getCause().getMessage());
    }


    @Test
    void constructor_ShouldInitializeWithDataSource() {
        // Act & Assert
        assertNotNull(databaseInitializationService);
    }
}