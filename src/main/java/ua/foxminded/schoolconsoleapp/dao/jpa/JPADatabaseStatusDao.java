package ua.foxminded.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.DatabaseStatusDao;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

@Repository
public class JPADatabaseStatusDao implements DatabaseStatusDao {
    private static final Logger logger = LoggerFactory.getLogger(JPADatabaseStatusDao.class);
    private static final String CHECK_TABLES_EXIST =
            "SELECT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_name = ?)";
    private static final String[] REQUIRED_TABLES = {"groups", "students", "courses"};

    private final EntityManager em;

    public JPADatabaseStatusDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean isDataExists() throws DAOException {
        try {
            logger.trace("Checking database status");

            for (String table : REQUIRED_TABLES) {
                Boolean exists = (Boolean) em.createNativeQuery(CHECK_TABLES_EXIST)
                        .setParameter(1, table)
                        .getSingleResult();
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