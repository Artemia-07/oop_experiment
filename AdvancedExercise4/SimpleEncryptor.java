import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class SimpleEncryptor {

    /**
     * Encrypts (or decrypts) a file using XOR cipher.
     * XOR is symmetric: applying the same key to encrypted data restores original.
     *
     * @param source      source file path
     * @param destination destination file path
     * @param key         byte key for XOR operation
     * @throws IOException if an I/O error occurs
     */
    public void encryptFile(Path source, Path destination, byte key) throws IOException {
        try (InputStream in = Files.newInputStream(source);
             OutputStream out = Files.newOutputStream(destination)) {
            byte[] buffer = new byte[8192]; 
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                for (int i = 0; i < bytesRead; i++) {
                    buffer[i] = (byte) (buffer[i] ^ key);
                }
                out.write(buffer, 0, bytesRead);
            }
        }
    }

    /**
     * Decrypts a file encrypted with the same XOR key.
     * Since XOR is symmetric, this simply calls encryptFile with the same key.
     *
     * @param source      encrypted file path
     * @param destination decrypted output path
     * @param key         same key used for encryption
     * @throws IOException if an I/O error occurs
     */
    public void decryptFile(Path source, Path destination, byte key) throws IOException {
        encryptFile(source, destination, key); 
    }

    public static void main(String[] args) {
        SimpleEncryptor encryptor = new SimpleEncryptor();
        Path original = Path.of("secret.txt");
        Path encrypted = Path.of("secret.enc");
        Path decrypted = Path.of("secret_decrypted.txt");

        byte key = 0x2A;

        try {
            encryptor.encryptFile(original, encrypted, key);
            System.out.println("Encrypted: " + original + " -> " + encrypted);
            encryptor.decryptFile(encrypted, decrypted, key);
            System.out.println("Decrypted: " + encrypted + " -> " + decrypted);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}