package ua.foxminded.schoolconsoleapp.domain;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserInput {

	private UserInput() {
		throw new IllegalStateException("Utility class");
	}

	static Logger logger = LoggerFactory.getLogger(UserInput.class);
	static Scanner scanner = new Scanner(System.in);

	public static int getUserChoice() {

		int choice = -1;
		while (choice < 1 || choice > 10) {
			logger.info("Please enter a number between 1 and 6 (0 for exit):");
			if (scanner.hasNextInt()) {
				choice = scanner.nextInt();
			} else {
				logger.error("Invalid input. Please enter a valid number.");
				scanner.next(); // Clear invalid input
			}
		}
		return choice;
	}

	public static int getNumber() {
		logger.info("Please enter a number:");
		if (scanner.hasNextInt()) {
			return scanner.nextInt();
		} else {
			logger.error("Invalid input. Please enter a valid number.");
			scanner.next(); // Clear invalid input
			return getNumber();
		}
	}

	public static String getStringInput() {
		logger.info("Please enter a string:");
		String input = scanner.nextLine();
		if (input.isEmpty()) {
			logger.error("Input cannot be empty. Please enter a valid string.");
			return getStringInput();
		}
		return input;
	}

}
