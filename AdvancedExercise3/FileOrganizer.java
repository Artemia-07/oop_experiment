import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileOrganizer {

    /**
     * Organizes files in sourceDir into subdirectories named after their extensions.
     * Files without extension go into "others". Subdirectories inside sourceDir are ignored.
     *
     * @param sourceDir the directory to organize
     */
    public void organizeDirectory(Path sourceDir) {
        if (!Files.isDirectory(sourceDir)) {
            System.err.println("Source is not a directory: " + sourceDir);
            return;
        }

        try (var stream = Files.newDirectoryStream(sourceDir, entry -> Files.isRegularFile(entry))) {
            for (Path file : stream) {
                String fileName = file.getFileName().toString();
                String extension = getExtension(fileName);

                Path targetDir = sourceDir.resolve(extension);
                Files.createDirectories(targetDir);

                Path targetFile = targetDir.resolve(fileName);
                Files.move(file, targetFile, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Moved: " + file + " -> " + targetFile);
            }
        } catch (IOException e) {
            System.err.println("Error organizing directory: " + e.getMessage());
        }
    }

    /**
     * Returns the extension (including the dot) or "others" if none.
     */
    private String getExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot == -1 || lastDot == fileName.length() - 1) {
            return "others";
        }
        return fileName.substring(lastDot + 1).toLowerCase();
    }

    public static void main(String[] args) {
        FileOrganizer organizer = new FileOrganizer();
        Path downloads = Path.of("test_downloads");
        organizer.organizeDirectory(downloads);
    }
}