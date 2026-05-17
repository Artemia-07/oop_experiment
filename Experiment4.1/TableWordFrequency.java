import java.io.*;
import java.util.*;

public class TableWordFrequency {
    public static void main(String[] args) {
        String fileName = "table.txt";

        // Step 1: Create the table file
        createTableFile(fileName);

        // Step 2: Read file and count words
        Map<String, Integer> wordCount = new HashMap<>();
        int totalWords = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split by spaces (adjust if your table uses tabs or commas)
                String[] words = line.trim().split("\\s+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                        totalWords++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        // Step 3: Output results
        System.out.println("\nTotal number of words: " + totalWords);
        System.out.println("Word frequencies:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            double frequency = (double) entry.getValue() / totalWords;
            System.out.printf("'%s' : %d times (%.3f)%n",
                              entry.getKey(), entry.getValue(), frequency);
        }
    }

    private static void createTableFile(String fileName) {
        // 4 rows, each with 5 words (space-separated)
        String[][] tableData = {
            {"apple", "banana", "apple", "cherry", "date"},
            {"banana", "date", "apple", "fig", "grape"},
            {"apple", "fig", "grape", "banana", "cherry"},
            {"date", "banana", "apple", "fig", "cherry"}
        };

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (String[] row : tableData) {
                writer.println(String.join(" ", row));
            }
            System.out.println("Table file '" + fileName + "' created successfully.");
        } catch (IOException e) {
            System.err.println("Error creating table file: " + e.getMessage());
        }
    }
}