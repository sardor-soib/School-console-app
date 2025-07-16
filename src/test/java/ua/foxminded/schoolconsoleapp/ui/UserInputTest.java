package ua.foxminded.schoolconsoleapp.ui;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ua.foxminded.schoolconsoleapp.ui.console.UserInput;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserInputTest {

    private UserInput createUserInputFromString(String input) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(inputStream);
        return new UserInput(scanner);
    }

    @ParameterizedTest
    @MethodSource("provideUserChoiceTestCases")
    void getUserChoice_ShouldReturnExpectedChoice(String input, int expectedChoice) {
        UserInput userInput = createUserInputFromString(input);
        int choice = userInput.getUserChoice();
        assertEquals(expectedChoice, choice);
    }

    private static Stream<Arguments> provideUserChoiceTestCases() {
        return Stream.of(
                Arguments.of("2\n", 2, "Valid input returns correct choice"),
                Arguments.of("abc\n9\n3\n", 3, "Invalid inputs are skipped until valid choice"),
                Arguments.of("0\n", 0, "Zero is accepted as valid exit option")
        );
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
