package ua.foxminded.schoolconsoleapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.SchoolManager;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SchoolConsoleAppTest {

    @Mock
    private SchoolManager schoolManager;

    @Test
    void main_ShouldStartApplicationSuccessfully() throws DomainException {
        ConfigurableApplicationContext mockContext = mock(ConfigurableApplicationContext.class);
        when(mockContext.getBean(SchoolManager.class)).thenReturn(schoolManager);

        try (MockedStatic<SpringApplication> springApplicationMock = mockStatic(SpringApplication.class)) {
            springApplicationMock.when(() -> SpringApplication.run(SchoolConsoleApp.class, new String[]{}))
                    .thenReturn(mockContext);

            SchoolConsoleApp.main(new String[]{});

            verify(mockContext).getBean(SchoolManager.class);
            verify(schoolManager).run();
        }
    }
}