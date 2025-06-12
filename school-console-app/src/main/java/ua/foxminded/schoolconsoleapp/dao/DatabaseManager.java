package ua.foxminded.schoolconsoleapp.dao;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseManager {

	private static DataSource dataSource;

	private DatabaseManager() {
	}

	public static void setDataSource(DataSource ds) {
		dataSource = ds;
	}

	public static Connection getConnection() throws SQLException {
		if (dataSource == null) {
			throw new IllegalStateException("DataSource is not set. Call setDataSource() first.");
		}
		return dataSource.getConnection();
	}
}
