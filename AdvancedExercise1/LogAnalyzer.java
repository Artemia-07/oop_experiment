import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LogAnalyzer {
    /**
     * Extracts lines containing "ERROR" or "CRITICAL" from a log file.
     *
     * @param logFilePath path to the log file
     * @return list of matching lines
     * @throws LogProcessingException if file cannot be read
     */
    public List<String> extractErrors(Path logFilePath) throws LogProcessingException {
        if (!Files.isReadable(logFilePath)) {
            throw new LogProcessingException("Log file does not exist or is not readable: " + logFilePath);
        }

        try (Stream<String> lines = Files.lines(logFilePath)) {
            return lines.filter(line -> line.contains("ERROR") || line.contains("CRITICAL"))
                        .collect(Collectors.toList());
        } catch (IOException e) {
            throw new LogProcessingException("Failed to read log file: " + logFilePath, e);
        }
    }

    /**
     * Writes a list of error lines to a report file (overwrites if exists).
     *
     * @param errors        list of error strings
     * @param reportFilePath path to the output file
     * @throws LogProcessingException if writing fails
     */
    public void writeReport(List<String> errors, Path reportFilePath) throws LogProcessingException {
        try {
            Files.write(reportFilePath, errors);
        } catch (IOException e) {
            throw new LogProcessingException("Failed to write report to: " + reportFilePath, e);
        }
    }

    public static void main(String[] args) {
        LogAnalyzer analyzer = new LogAnalyzer();
        Path logPath = Path.of("server.log");
        Path reportPath = Path.of("error_report.txt");

        try {
            List<String> criticalErrors = analyzer.extractErrors(logPath);
            analyzer.writeReport(criticalErrors, reportPath);
            System.out.println("Report written with " + criticalErrors.size() + " entries.");
        } catch (LogProcessingException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}