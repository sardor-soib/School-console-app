package ua.foxminded.schoolconsoleapp;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import ua.foxminded.schoolconsoleapp.service.DomainException;
import ua.foxminded.schoolconsoleapp.service.SchoolManager;

@SpringBootApplication
public class SchoolConsoleApp {

    private static final Logger logger = LoggerFactory.getLogger(SchoolConsoleApp.class);

    public static void main(String[] args) throws DomainException {
        ApplicationContext context = SpringApplication.run(SchoolConsoleApp.class, args);

        try {
            SchoolManager schoolManager = context.getBean(SchoolManager.class);
            schoolManager.run();

        } catch (DomainException e) {
            logger.error("School manager failed to start", e);
            throw new DomainException();
        } catch (Exception e) {
            logger.error("Unexpected error", e);
            System.exit(1);
        }
    }
}

