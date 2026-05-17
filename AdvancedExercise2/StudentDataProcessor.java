import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StudentDataProcessor {
    /**
     * Reads students.csv, calculates average grade for each student,
     * and writes a JSON-like report to averages.txt.
     *
     * @param csvPath  path to input CSV file
     * @param outputPath path to output file
     */
    public void processGrades(Path csvPath, Path outputPath) {
        List<Integer> ids = new ArrayList<>();
        List<String> names = new ArrayList<>();
        List<Double> mathGrades = new ArrayList<>();
        List<Double> scienceGrades = new ArrayList<>();
        List<Double> englishGrades = new ArrayList<>();
        List<Double> averages = new ArrayList<>();

        try (var lines = Files.lines(csvPath)) {
            lines.skip(1).forEach(line -> {
                String[] parts = line.split(",");
                if (parts.length < 5) {
                    System.err.println("Skipping malformed line: " + line);
                    return;
                }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double math = Double.parseDouble(parts[2].trim());
                    double science = Double.parseDouble(parts[3].trim());
                    double english = Double.parseDouble(parts[4].trim());
                    double avg = (math + science + english) / 3.0;

                    ids.add(id);
                    names.add(name);
                    mathGrades.add(math);
                    scienceGrades.add(science);
                    englishGrades.add(english);
                    averages.add(avg);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid number format in line: " + line + " - skipping student");
                }
            });

            StringBuilder sb = new StringBuilder();
            sb.append("{\n");
            sb.append("  \"ID\": ").append(ids).append(",\n");
            sb.append("  \"Name\": ").append(names).append(",\n");
            sb.append("  \"MathGrade\": ").append(mathGrades).append(",\n");
            sb.append("  \"ScienceGrade\": ").append(scienceGrades).append(",\n");
            sb.append("  \"EnglishGrade\": ").append(englishGrades).append(",\n");
            sb.append("  \"Average\": ").append(averages).append("\n");
            sb.append("}");

            Files.writeString(outputPath, sb.toString());
            System.out.println("Report written to " + outputPath);

        } catch (IOException e) {
            System.err.println("Error processing file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        StudentDataProcessor processor = new StudentDataProcessor();
        processor.processGrades(Path.of("students.csv"), Path.of("averages.txt"));
    }
}