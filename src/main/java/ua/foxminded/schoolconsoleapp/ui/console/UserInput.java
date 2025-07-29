package ua.foxminded.schoolconsoleapp.ui.console;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class UserInput {

    Logger logger = LoggerFactory.getLogger(UserInput.class);
    Scanner scanner;

    public UserInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getUserChoice() {
        int choice = -1;
        while (choice < 0 || choice > 6) {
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

    public int getNumber() {
        while (true) {
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character
                return number;
            } else {
                logger.error("Invalid input. Please enter a valid integer number.");
                scanner.next(); // Clear invalid input
            }
        }
    }

    public Long getNumberAsLong() {
        while (true) {
            if (scanner.hasNextLong()) {
                Long number = scanner.nextLong();
                scanner.nextLine(); // Clear the newline character
                return number;
            } else {
                logger.error("Invalid input. Please enter a valid long number.");
                scanner.next(); // Clear invalid input
            }
        }
    }


    public String getStringInput() {
        while (true) {
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                return input;
            }
            logger.error("Input cannot be empty. Please enter a valid string.");
        }
    }

}
