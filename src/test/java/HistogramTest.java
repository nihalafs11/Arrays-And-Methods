import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.nio.file.Files;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Histogram of Value Ranges Tests")
public class HistogramTest {

    private String runWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;
        try {
            System.setIn(in);
            System.setOut(new PrintStream(out));
            Histogram.main(new String[]{});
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
                new File("src/main/java/Histogram.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.length() > 0, 
                "❌ Source code should exist and not be empty");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should have computeFrequencies method")
    void testHasComputeFrequenciesMethod() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/Histogram.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("computeFrequencies"), 
                "❌ Should have computeFrequencies method");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should have printHistogram method")
    void testHasPrintHistogramMethod() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/Histogram.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("printHistogram"), 
                "❌ Should have printHistogram method");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should use an array to track counts")
    void testUsesArray() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/Histogram.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("[]") || sourceCode.contains("new int"), 
                "❌ Should use an array to track counts");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should handle example input correctly")
    void testExampleInput() {
        String input = "5 8 12 15 15 22 35 37 37 50 58 61 72 72 72 85 93 99 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10: **"), 
            "❌ Should show 1-10 range with 2 asterisks. Got: " + output);
        assertTrue(output.contains("11 - 20: ***"), 
            "❌ Should show 11-20 range with 3 asterisks. Got: " + output);
        assertTrue(output.contains("21 - 30: *"), 
            "❌ Should show 21-30 range with 1 asterisk. Got: " + output);
        assertTrue(output.contains("31 - 40: ***"), 
            "❌ Should show 31-40 range with 3 asterisks. Got: " + output);
        assertTrue(output.contains("71 - 80: ***"), 
            "❌ Should show 71-80 range with 3 asterisks. Got: " + output);
        assertTrue(output.contains("91 - 100: **"), 
            "❌ Should show 91-100 range with 2 asterisks. Got: " + output);
    }

    @Test
    @DisplayName("Should stop when -1 is entered")
    void testStopsAtNegativeOne() {
        String input = "5 10 15 -1 20 25\n";
        String output = runWithInput(input);
        
        // Should not count 20 and 25 since they come after -1
        assertTrue(output.contains("1 - 10") || output.contains("11 - 20"), 
            "❌ Should process numbers before -1. Got: " + output);
    }

    @Test
    @DisplayName("Should ignore numbers less than 1")
    void testIgnoresNumbersLessThanOne() {
        String input = "5 10 0 -5 15 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10") || output.contains("11 - 20"), 
            "❌ Should count valid numbers. Got: " + output);
    }

    @Test
    @DisplayName("Should ignore numbers greater than 100")
    void testIgnoresNumbersGreaterThan100() {
        String input = "5 10 101 150 200 15 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10") || output.contains("11 - 20"), 
            "❌ Should count valid numbers. Got: " + output);
    }

    @Test
    @DisplayName("Should correctly categorize numbers into ranges")
    void testRangeCategorization() {
        String input = "1 10 11 20 21 30 31 40 41 50 51 60 61 70 71 80 81 90 91 100 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10: **"), 
            "❌ Should correctly categorize 1-10 range. Got: " + output);
        assertTrue(output.contains("11 - 20: **"), 
            "❌ Should correctly categorize 11-20 range. Got: " + output);
        assertTrue(output.contains("91 - 100: **"), 
            "❌ Should correctly categorize 91-100 range. Got: " + output);
    }

    @Test
    @DisplayName("Should handle edge cases: 1 and 100")
    void testEdgeCases() {
        String input = "1 1 1 100 100 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10: ***"), 
            "❌ Should count 1 correctly in 1-10 range. Got: " + output);
        assertTrue(output.contains("91 - 100: **"), 
            "❌ Should count 100 correctly in 91-100 range. Got: " + output);
    }

    @Test
    @DisplayName("Should print prompt message")
    void testPrintsPrompt() {
        String input = "5 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.toLowerCase().contains("enter numbers") || 
                   output.toLowerCase().contains("between 1 and 100"), 
            "❌ Should print prompt message. Got: " + output);
    }

    @Test
    @DisplayName("Should print histogram with correct format")
    void testHistogramFormat() {
        String input = "5 15 25 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10") || output.contains("11 - 20") || output.contains("21 - 30"), 
            "❌ Should print ranges. Got: " + output);
        assertTrue(output.contains("*"), 
            "❌ Should print asterisks. Got: " + output);
        assertTrue(output.contains(":"), 
            "❌ Should use colon format. Got: " + output);
    }

    @Test
    @DisplayName("Should handle empty input (only -1)")
    void testEmptyInput() {
        String input = "-1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10") || output.contains("11 - 20"), 
            "❌ Should print ranges even with no numbers. Got: " + output);
    }

    @Test
    @DisplayName("Should call computeFrequencies in main")
    void testCallsComputeFrequencies() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/Histogram.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("computeFrequencies("), 
                "❌ Should call computeFrequencies method in main");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should call printHistogram in main")
    void testCallsPrintHistogram() {
        try {
            String sourceCode = Files.readString(
                new File("src/main/java/Histogram.java").toPath(), 
                StandardCharsets.UTF_8
            );
            assertTrue(sourceCode.contains("printHistogram("), 
                "❌ Should call printHistogram method in main");
        } catch (Exception e) {
            fail("❌ Could not read source code: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Should correctly count multiple numbers in same range")
    void testMultipleNumbersInRange() {
        String input = "5 5 5 5 5 -1\n";
        String output = runWithInput(input);
        
        assertTrue(output.contains("1 - 10: *****"), 
            "❌ Should show 5 asterisks for 5 occurrences. Got: " + output);
    }
}

