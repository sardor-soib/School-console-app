package ua.foxminded.schoolconsoleapp.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import ua.foxminded.schoolconsoleapp.dao.DatabaseStatusDao;
import ua.foxminded.schoolconsoleapp.service.DatabaseInitializationService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;

@Component
@EnableTransactionManagement
@Order(1) // Ensures this runs early in the application startup
public class DatabaseInitializationRunner implements ApplicationRunner {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializationRunner.class);

    private final DatabaseInitializationService databaseInitializationService;
    private final DatabaseStatusDao databaseStatusDao;

    @Autowired
    public DatabaseInitializationRunner(DatabaseInitializationService databaseInitializationService, DatabaseStatusDao databaseStatusDao) {
        this.databaseInitializationService = databaseInitializationService;
        this.databaseStatusDao = databaseStatusDao;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        try {
            if (!databaseStatusDao.isDataExists()) {
                logger.trace("Database is empty. Starting data generation...");
                databaseInitializationService.generateData();
                logger.trace("Data generation completed successfully");
            } else {
                logger.trace("Database already contains data. Skipping generation.");
            }
        } catch (Exception e) {
            throw new DomainException("Database initialization failed", e);
        }
    }
}