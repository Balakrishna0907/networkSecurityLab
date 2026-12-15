import javax.crypto.SecretKey;
import java.io.File;

public class TestAESFileCrypto {
    public static void main(String[] args) {
        AESFileCrypto aesCrypto = new AESFileCrypto();

        File plain = new File("plaintext.txt");
        File enc = new File("encrypted.dat");
        File dec = new File("decrypted.txt");

        try {
            aesCrypto.createSampleFile(plain, "Confidential Network Security Payload - Lab 19.");
            SecretKey key = aesCrypto.generateKey();

            aesCrypto.encryptFile(plain, enc, key);
            System.out.println("Encrypted file created: " + enc.getName());

            aesCrypto.decryptFile(enc, dec, key);
            System.out.println("Decrypted file created: " + dec.getName());
        } catch (Exception e) {
            System.err.println("AES File Crypto Failed: " + e.getMessage());
        }
    }
}
