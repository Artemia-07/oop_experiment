import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class CreateFile {
    public static void main(String[] args) {
        String fileName = "sample2.txt";

        // Try-with-resources ensures file is closed automatically
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Hello, this is the first line.");
            writer.println("Java file handling is powerful.");
            writer.println("This will overwrite any existing content.");
            System.out.println("File '" + fileName + "' created and written successfully.");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}