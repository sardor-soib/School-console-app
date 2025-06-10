package ua.foxminded.schoolconsoleapp.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.foxminded.schoolconsoleapp.dao.DAOException;

public class Main {

	private static Logger logger = LoggerFactory.getLogger(Main.class);

	public static void main(String[] args) throws DAOException {
		try {
			SchoolManager schoolManager = new SchoolManagerImpl();
			schoolManager.run();
		} catch (DAOException e) {
			logger.error("Error initializing school manager", e);
		}

	}

}
