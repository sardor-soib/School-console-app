package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DaoFactory {

	private DaoFactory() {
		throw new IllegalStateException("Utility class");
	}

	private static Logger logger = LoggerFactory.getLogger(DaoFactory.class);
	
	public static Connection getConnection() throws SQLException {
		try {
			return DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "12345");
		} catch (SQLException e) {
			logger.error("Connection failed:", e);
			throw new SQLException();
		}
	}
}
