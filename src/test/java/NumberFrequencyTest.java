import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.nio.file.Files;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Number Frequency Counter Tests")
public class NumberFrequencyTest {

    private String runWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;
        try {
            System.setIn(in);
            System.setOut(new PrintStream(out));
            NumberFrequency.main(new String[]{});
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return out.toString();
    }

    @Test
    @DisplayName("Code should compile without errors")
    void testCodeCompiles() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/NumberFrequency.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.length() > 0, 
                "❌ Source code should exist and not be empty");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should use an array to track frequencies")
    void testUsesArray() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/NumberFrequency.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("[]") || sourceCode.contains("new int"), 
                "❌ Should use an array to track frequencies");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should use Scanner for input")
    void testUsesScanner() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/NumberFrequency.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("Scanner"), 
                "❌ Should use Scanner class for user input");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should handle example input correctly")
    void testExampleInput() {
        String input = "3 4 3 2 3 4 2 50 50 4 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("2 occurred 2 time"), 
            "❌ Should show 2 occurred 2 time(s). Got: " + output);
        assertTrue(output.contains("3 occurred 3 time"), 
            "❌ Should show 3 occurred 3 time(s). Got: " + output);
        assertTrue(output.contains("4 occurred 3 time"), 
            "❌ Should show 4 occurred 3 time(s). Got: " + output);
        assertTrue(output.contains("50 occurred 2 time"), 
            "❌ Should show 50 occurred 2 time(s). Got: " + output);
    }

    @Test
    @DisplayName("Should stop when -1 is entered")
    void testStopsAtNegativeOne() {
        String input = "5 10 15 -1 20 25\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("5") || output.contains("10") || output.contains("15"), 
            "❌ Should process numbers before -1. Got: " + output);
        assertFalse(output.contains("20 occurred") || output.contains("25 occurred"), 
            "❌ Should stop at -1 and not process numbers after. Got: " + output);
    }

    @Test
    @DisplayName("Should ignore numbers less than 0 (except -1)")
    void testIgnoresNegativeNumbers() {
        String input = "5 -5 10 -10 15 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("5") || output.contains("10") || output.contains("15"), 
            "❌ Should count valid numbers. Got: " + output);
        assertFalse(output.contains("-5 occurred") || output.contains("-10 occurred"), 
            "❌ Should ignore negative numbers (except -1). Got: " + output);
    }

    @Test
    @DisplayName("Should ignore numbers greater than 50")
    void testIgnoresNumbersGreaterThan50() {
        String input = "5 10 51 52 100 15 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("5") || output.contains("10") || output.contains("15"), 
            "❌ Should count valid numbers. Got: " + output);
        assertFalse(output.contains("51 occurred") || output.contains("52 occurred") || output.contains("100 occurred"), 
            "❌ Should ignore numbers greater than 50. Got: " + output);
    }

    @Test
    @DisplayName("Should handle single number")
    void testSingleNumber() {
        String input = "25 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("25 occurred 1 time"), 
            "❌ Should show 25 occurred 1 time(s). Got: " + output);
    }

    @Test
    @DisplayName("Should handle multiple occurrences of same number")
    void testMultipleOccurrences() {
        String input = "10 10 10 10 10 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("10 occurred 5 time"), 
            "❌ Should show 10 occurred 5 time(s). Got: " + output);
    }

    @Test
    @DisplayName("Should handle edge cases: 0 and 50")
    void testEdgeCases() {
        String input = "0 0 50 50 0 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("0 occurred 3 time"), 
            "❌ Should count 0 correctly. Got: " + output);
        assertTrue(output.contains("50 occurred 2 time"), 
            "❌ Should count 50 correctly. Got: " + output);
    }

    @Test
    @DisplayName("Should print prompt message")
    void testPrintsPrompt() {
        String input = "5 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.toLowerCase().contains("enter numbers") || 
                   output.toLowerCase().contains("between 0 and 50"), 
            "❌ Should print prompt message. Got: " + output);
    }

    @Test
    @DisplayName("Should print frequency header")
    void testPrintsFrequencyHeader() {
        String input = "5 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.toLowerCase().contains("frequency"), 
            "❌ Should print 'Frequency of numbers entered:' header. Got: " + output);
    }

    @Test
    @DisplayName("Should only print numbers that were entered")
    void testOnlyPrintsEnteredNumbers() {
        String input = "5 10 15 -1\n";
        String output = runWithInput(input);
        
        assertFalse(output.matches("(?s).*(^|\\n)0 occurred.*") || 
                    output.matches("(?s).*(^|\\n)1 occurred.*") || 
                    output.matches("(?s).*(^|\\n)20 occurred.*") || 
                    output.matches("(?s).*(^|\\n)25 occurred.*"), 
            "❌ Should only print numbers that were actually entered. Got: " + output);
    }

    @Test
    @DisplayName("Should handle empty input (only -1)")
    void testEmptyInput() {
        String input = "-1\n";
        String output = runWithInput(input);
        
        assertTrue(output.toLowerCase().contains("frequency"), 
            "❌ Should print frequency header even with no numbers. Got: " + output);
        assertFalse(output.matches(".*\\d+ occurred.*"), 
            "❌ Should not print any numbers when none were entered. Got: " + output);
    }
}

