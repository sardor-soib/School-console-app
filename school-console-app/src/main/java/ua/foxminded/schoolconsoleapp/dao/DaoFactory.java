package ua.foxminded.schoolconsoleapp.dao;

import java.sql.Connection;
import java.sql.SQLException;

public class DaoFactory {

	private DaoFactory() {
	    throw new IllegalStateException("Utility class");
	  }

	public static Connection getConnection() throws SQLException {
		return DatabaseManager.getConnection();
	}
}
