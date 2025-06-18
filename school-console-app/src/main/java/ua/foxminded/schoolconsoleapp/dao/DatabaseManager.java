package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    private static String DB_ENV; 

    private static final String POSTGRES_URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String POSTGRES_USER = "postgres";
    private static final String POSTGRES_PASSWORD = "12345";

    private static final String H2_URL = "jdbc:h2:mem:testdb;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1";
    private static final String H2_USER = "sa";
    private static final String H2_PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        if ("h2".equalsIgnoreCase(DB_ENV)) {
            return DriverManager.getConnection(H2_URL, H2_USER, H2_PASSWORD);
        } else {
            return DriverManager.getConnection(POSTGRES_URL, POSTGRES_USER, POSTGRES_PASSWORD);
        }
    }
    
    public static void setDatabaseEnvironment(String dbEnv) {
		System.setProperty("db.env", dbEnv);
	}
}
