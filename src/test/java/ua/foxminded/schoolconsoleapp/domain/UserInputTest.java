package ua.foxminded.schoolconsoleapp.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

public class UserInputTest {

    @Test
    void getUserChoice_validInput_returnInput() {
        String simulatedInput = "3\n";
        UserInput userInput = new UserInput(new Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));
        assertEquals(3, userInput.getUserChoice());
    }

    @Test
    void getUserChoice_invalidThenValidInput_returnValidInput() {
        String simulatedInput = "abc\n7\n2\n";
        UserInput userInput = new UserInput(new Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));
        assertEquals(2, userInput.getUserChoice());
    }

    @Test
    void getNumber_validInput_returnNumber() {
        String simulatedInput = "42\n";
        UserInput userInput = new UserInput(new Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));
        assertEquals(42, userInput.getNumber());
    }

    @Test
    void getNumber_invalidThenValidInput_returnNumber() {
        String simulatedInput = "notanumber\n100\n";
        UserInput userInput = new UserInput(new Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));
        assertEquals(100, userInput.getNumber());
    }

    @Test
    void getStringInput_nonEmptyInput_returnString() {
        String simulatedInput = "Hello World\n";
        UserInput userInput = new UserInput(new Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));
        assertEquals("Hello World", userInput.getStringInput());
    }

    @Test
    void getStringInput_emptyThenValidInput_returnString() {
        String simulatedInput = "   \nText\n";
        UserInput userInput = new UserInput(new Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));
        assertEquals("Text", userInput.getStringInput());
    }
}
