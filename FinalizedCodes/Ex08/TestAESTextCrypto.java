// Import SecretKey to hold the generated AES encryption key
import javax.crypto.SecretKey;
// Import Scanner to read plaintext input from the user
import java.util.Scanner;

public class TestAESTextCrypto {
    // Program entry point
    public static void main(String[] args) {
        // Create a Scanner to capture keyboard input from standard input
        Scanner sc = new Scanner(System.in);
        // Create an instance of AESTextCrypto to access encryption and decryption methods
        AESTextCrypto aesCrypto = new AESTextCrypto();

        try {
            // Prompt the user to enter a plaintext message to encrypt
            System.out.print("Enter text to encrypt: ");
            // Read the full line of plaintext entered by the user
            String plainText = sc.nextLine();

            // Generate a fresh 128-bit AES secret key
            SecretKey key = aesCrypto.generateKey();

            // Encrypt the plaintext string and store the Base64-encoded IV + ciphertext
            String encryptedText = aesCrypto.encryptText(plainText, key);
            // Display the encrypted Base64 output
            System.out.println("Encrypted (Base64): " + encryptedText);

            // Decrypt the Base64 string back into plaintext using the same secret key
            String decryptedText = aesCrypto.decryptText(encryptedText, key);
            // Display the recovered plaintext to confirm decryption succeeded
            System.out.println("Decrypted Text    : " + decryptedText);
        } catch (Exception e) {
            // Print any encryption, decryption, or input error to standard error
            System.err.println("AES Text Crypto Failed: " + e.getMessage());
        } finally {
            // Close the Scanner to release the input stream resource
            sc.close();
        }
    }
}
