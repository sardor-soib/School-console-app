package ua.foxminded.schoolconsoleapp.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.service.DatabaseInitializationService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;

import javax.sql.DataSource;

@Component
public class DatabaseInitializationServiceImpl implements DatabaseInitializationService {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializationServiceImpl.class);
    private static final String INIT_SCRIPT = "db/migration/V1__Init.sql";
    private final DataSource dataSource;

    @Autowired
    public DatabaseInitializationServiceImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void generateData() throws DomainException {
        logger.trace("Starting data generation from SQL script...");
        try {
            ResourceDatabasePopulator resourceDatabasePopulator = new ResourceDatabasePopulator(
                    true, // continueOnError
                    false,
                    "UTF-8",
                    new ClassPathResource(INIT_SCRIPT));
            resourceDatabasePopulator.execute(dataSource);
            logger.info("Data generation completed successfully");
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("relation already exists")) {
                logger.warn("Tables already exist, skipping initialization");
                return;
            }
            throw new DomainException("Failed to generate data", e);
        }
    }
}