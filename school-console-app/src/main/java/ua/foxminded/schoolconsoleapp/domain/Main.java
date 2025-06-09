package ua.foxminded.schoolconsoleapp.domain;

import java.util.logging.Level;
import java.util.logging.Logger;

import ua.foxminded.schoolconsoleapp.dao.DAOException;

public class Main {
	
	static Logger logger = Logger.getLogger(Main.class.getName());

	public static void main(String[] args) throws DAOException {
		try {
			SchoolManager schoolManager = new SchoolManagerImpl();
			schoolManager.run();
		}catch(DAOException e) {
			logger.log(Level.SEVERE,"Error initializing school manager: " + e.getMessage());
		}

	}

}
