import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AppendToFile {
    public static void main(String[] args) {
        String fileName = "sample2.txt";

        // true as second parameter enables append mode
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {
            writer.println("This line is appended.");
            writer.println("Another appended line.");
            System.out.println("Content appended successfully to '" + fileName + "'.");
        } catch (IOException e) {
            System.err.println("Error appending to file: " + e.getMessage());
        }
    }
}