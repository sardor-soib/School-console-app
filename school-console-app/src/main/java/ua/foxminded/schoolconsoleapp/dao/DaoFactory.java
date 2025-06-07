package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class DaoFactory {

	private DaoFactory() {
		throw new IllegalStateException("Utility class");
	}

	static final Logger logger = Logger.getLogger(DaoFactory.class.getName());

	static Connection getConnection() throws SQLException {
		try {
			return DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "12345");
		} catch (SQLException e) {
			logger.severe("Connection failed: " + e.getMessage());
			throw new SQLException();
		}
	}
}
