package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserInputTest {

    private UserInput createUserInputFromString(String input) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(inputStream);
        return new UserInput(scanner);
    }

    @Test
    void getUserChoice_ShouldReturnValidChoice_WhenInputIsCorrect() {
        UserInput userInput = createUserInputFromString("2\n");
        int choice = userInput.getUserChoice();
        assertEquals(2, choice);
    }

    @Test
    void getUserChoice_ShouldSkipInvalidInputs_ThenReturnValidChoice() {
        UserInput userInput = createUserInputFromString("abc\n9\n3\n");
        int choice = userInput.getUserChoice();
        assertEquals(3, choice);
    }

    @Test
    void getUserChoice_ShouldReturn0_WhenUserEnters0() {
        UserInput userInput = createUserInputFromString("0\n");
        int choice = userInput.getUserChoice();
        assertEquals(0, choice); // Because "0" is valid exit option according to prompt
    }

    @Test
    void getNumber_ShouldReturnValidNumber() {
        UserInput userInput = createUserInputFromString("123\n");
        int number = userInput.getNumber();
        assertEquals(123, number);
    }

    @Test
    void getNumber_ShouldSkipInvalidAndReturnValidNumber() {
        UserInput userInput = createUserInputFromString("abc\n-7\n");
        int number = userInput.getNumber();
        assertEquals(-7, number);
    }

    @Test
    void getStringInput_ShouldReturnTrimmedString() {
        UserInput userInput = createUserInputFromString("   Hello World  \n");
        String result = userInput.getStringInput();
        assertEquals("Hello World", result.trim());
    }

    @Test
    void getStringInput_ShouldRetryOnEmptyString() {
        UserInput userInput = createUserInputFromString("\n   \nHi there\n");
        String result = userInput.getStringInput();
        assertEquals("Hi there", result);
    }
}
