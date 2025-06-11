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
				scanner.nextLine(); // Clear the newline character
			} else {
				logger.error("Invalid input. Please enter a valid number.");
				scanner.next(); // Clear invalid input
			}
		}
		return choice;
	}

	public static int getNumber() {
		while (true) {
			if (scanner.hasNextInt()) {
				int number = scanner.nextInt();
				scanner.nextLine(); // Clear the newline character left in the input buffer
				return number;
			} else {
				logger.error("Invalid input. Please enter a valid number.");
				scanner.next(); // Clear the invalid input to avoid an infinite loop
			}
		}
	}

	public static String getStringInput() {
		while (true) {
			String input = scanner.nextLine();
			if (!input.trim().isEmpty()) {
				return input;
			}
			logger.error("Input cannot be empty. Please enter a valid string.");
		}
	}

}
