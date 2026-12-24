import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Arrays;
import java.util.Base64;

/**
 * Utility class for encrypting and decrypting UTF-8 text strings using
 * AES-128 in CBC mode with PKCS5 padding.
 *
 * <p>Each encrypted output prepends a freshly generated 16-byte random IV to the
 * ciphertext and encodes the combined bytes as a Base64 string so it can be safely
 * printed or transmitted as text.
 */
public class AESTextCrypto {
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int KEY_SIZE = 128;
    private static final int IV_SIZE = 16;

    /**
     * Generates a new random 128-bit AES secret key.
     *
     * @return a newly generated {@link SecretKey} for AES encryption and decryption
     * @throws NoSuchAlgorithmException if the AES algorithm is not available in the JVM
     */
    public SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(KEY_SIZE);
        return keyGen.generateKey();
    }

    /**
     * Encrypts a plaintext string using AES/CBC/PKCS5Padding and a random 16-byte IV.
     *
     * @param plainText the UTF-8 text message to encrypt
     * @param key the AES {@link SecretKey} used for encryption
     * @return a Base64-encoded string containing the 16-byte IV followed by the ciphertext bytes
     * @throws GeneralSecurityException if cipher initialization or encryption fails
     */
    public String encryptText(String plainText, SecretKey key) throws GeneralSecurityException {
        byte[] iv = generateRandomIv();
        Cipher cipher = initCipher(Cipher.ENCRYPT_MODE, key, iv);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        byte[] combined = new byte[iv.length + encryptedBytes.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

        return Base64.getEncoder().encodeToString(combined);
    }

    /**
     * Decrypts a Base64-encoded string produced by {@link #encryptText(String, SecretKey)}.
     * Extracts the leading 16-byte IV and uses it to decrypt the remaining ciphertext bytes.
     *
     * @param cipherTextBase64 the Base64-encoded IV + ciphertext string to decrypt
     * @param key the same AES {@link SecretKey} that was used during encryption
     * @return the recovered UTF-8 plaintext string
     * @throws IllegalArgumentException if the decoded payload is shorter than the 16-byte IV header
     * @throws GeneralSecurityException if cipher initialization or decryption fails
     */
    public String decryptText(String cipherTextBase64, SecretKey key) throws GeneralSecurityException {
        byte[] combined = Base64.getDecoder().decode(cipherTextBase64);
        if (combined.length < IV_SIZE) {
            throw new IllegalArgumentException("Invalid ciphertext: missing IV header");
        }

        byte[] iv = Arrays.copyOfRange(combined, 0, IV_SIZE);
        byte[] encryptedBytes = Arrays.copyOfRange(combined, IV_SIZE, combined.length);

        Cipher cipher = initCipher(Cipher.DECRYPT_MODE, key, iv);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

    /**
     * Generates a cryptographically strong random 16-byte initialization vector (IV).
     *
     * @return a 16-byte array filled with random bytes
     */
    private byte[] generateRandomIv() {
        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);
        return iv;
    }

    /**
     * Initializes an AES/CBC/PKCS5Padding {@link Cipher} in either encrypt or decrypt mode.
     *
     * @param mode {@link Cipher#ENCRYPT_MODE} or {@link Cipher#DECRYPT_MODE}
     * @param key the AES {@link SecretKey}
     * @param iv the 16-byte initialization vector
     * @return the initialized {@link Cipher} instance
     * @throws GeneralSecurityException if the transformation is unavailable or key/IV are invalid
     */
    private Cipher initCipher(int mode, SecretKey key, byte[] iv) throws GeneralSecurityException {
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(mode, key, ivSpec);
        return cipher;
    }
}
