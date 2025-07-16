package ua.foxminded.schoolconsoleapp.dao.jdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.DatabaseStatusDao;

@Repository
public class JdbcDatabaseStatusDao implements DatabaseStatusDao {
    private static final Logger logger = LoggerFactory.getLogger(JdbcDatabaseStatusDao.class);
    private static final String CHECK_TABLES_EXIST =
            "select exists (select from information_schema.tables where table_name = ?) as table_exists";
    private static final String[] REQUIRED_TABLES = {"groups", "students", "courses"};

    private final JdbcTemplate jdbcTemplate;

    public JdbcDatabaseStatusDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean isDataExists() throws DAOException {
        try {
            logger.trace("Checking database status");

            // First check if all required tables exist
            for (String table : REQUIRED_TABLES) {
                Boolean exists = jdbcTemplate.queryForObject(CHECK_TABLES_EXIST, Boolean.class, table);
                if (exists == null || !exists) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            throw new DAOException("Failed to check database status", e);
        }
    }
}