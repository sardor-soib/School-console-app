package ua.foxminded.schoolconsoleapp;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.SchoolManager;

@SpringBootApplication
@EnableTransactionManagement
@ComponentScan(basePackages = "ua.foxminded.schoolconsoleapp")
public class SchoolConsoleApp {
    private static final Logger logger = LoggerFactory.getLogger(SchoolConsoleApp.class);

    public static void main(String[] args) {
        try {
            ApplicationContext context = SpringApplication.run(SchoolConsoleApp.class, args);
            SchoolManager schoolManager = context.getBean(SchoolManager.class);
            schoolManager.run();
        } catch (DomainException e) {
            logger.error("School manager failed to start: {}", e.getMessage(), e);
            System.exit(1);
        } catch (Exception e) {
            logger.error("Unexpected error occurred: {}", e.getMessage(), e);
            System.exit(1);
        }
    }
}

