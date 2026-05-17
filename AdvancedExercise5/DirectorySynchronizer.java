import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileTime;

public class DirectorySynchronizer {

    /**
     * Synchronizes top-level files from sourceDir to backupDir.
     * Copies only if file in sourceDir is newer (by last modified time) or missing in backup.
     *
     * @param sourceDir source directory (must exist and be readable)
     * @param backupDir backup directory (will be created if missing)
     * @throws IOException if an I/O error occurs
     */
    public void sync(Path sourceDir, Path backupDir) throws IOException {
        if (!Files.isDirectory(sourceDir)) {
            throw new IllegalArgumentException("Source is not a directory: " + sourceDir);
        }

        if (!Files.exists(backupDir)) {
            Files.createDirectories(backupDir);
            System.out.println("Created backup directory: " + backupDir);
        } else if (!Files.isDirectory(backupDir)) {
            throw new IllegalArgumentException("Backup path exists but is not a directory: " + backupDir);
        }

        try (var stream = Files.newDirectoryStream(sourceDir, entry -> Files.isRegularFile(entry))) {
            for (Path sourceFile : stream) {
                Path backupFile = backupDir.resolve(sourceFile.getFileName());
                boolean shouldCopy = false;

                if (!Files.exists(backupFile)) {
                    shouldCopy = true;
                    System.out.println("New file: " + sourceFile.getFileName());
                } else {
                    FileTime sourceTime = Files.getLastModifiedTime(sourceFile);
                    FileTime backupTime = Files.getLastModifiedTime(backupFile);
                    if (sourceTime.compareTo(backupTime) > 0) {
                        shouldCopy = true;
                        System.out.println("Updated file: " + sourceFile.getFileName() +
                                           " (source newer)");
                    }
                }

                if (shouldCopy) {
                    Files.copy(sourceFile, backupFile, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("  Copied to: " + backupFile);
                }
            }
        }
    }

    public static void main(String[] args) {
        DirectorySynchronizer syncer = new DirectorySynchronizer();
        Path source = Path.of("source_files");
        Path backup = Path.of("backup_files");

        try {
            syncer.sync(source, backup);
            System.out.println("Synchronization complete.");
        } catch (IOException e) {
            System.err.println("Sync error: " + e.getMessage());
        }
    }
}