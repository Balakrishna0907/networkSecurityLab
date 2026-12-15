import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.*;

public class AESFileCrypto {
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int KEY_SIZE = 128;
    private static final int IV_SIZE = 16;

    public void createSampleFile(File file, String content) throws IOException {
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.println(content);
        }
    }

    public SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(KEY_SIZE);
        return keyGen.generateKey();
    }

    public void encryptFile(File inputFile, File outputFile, SecretKey key)
            throws GeneralSecurityException, IOException {
        byte[] iv = generateRandomIv();
        Cipher cipher = initCipher(Cipher.ENCRYPT_MODE, key, iv);

        try (
            FileOutputStream fos = new FileOutputStream(outputFile);
            FileInputStream fis = new FileInputStream(inputFile)
        ) {
            fos.write(iv);
            try (CipherOutputStream cos = new CipherOutputStream(fos, cipher)) {
                transferStreams(fis, cos);
            }
        }
    }

    public void decryptFile(File encryptedFile, File decryptedFile, SecretKey key)
            throws GeneralSecurityException, IOException {
        try (FileInputStream fis = new FileInputStream(encryptedFile)) {
            byte[] iv = readIvHeader(fis);
            Cipher cipher = initCipher(Cipher.DECRYPT_MODE, key, iv);

            try (
                CipherInputStream cis = new CipherInputStream(fis, cipher);
                FileOutputStream fos = new FileOutputStream(decryptedFile)
            ) {
                transferStreams(cis, fos);
            }
        }
    }

    private byte[] generateRandomIv() {
        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);
        return iv;
    }

    private byte[] readIvHeader(InputStream in) throws IOException {
        byte[] iv = new byte[IV_SIZE];
        if (in.read(iv) != IV_SIZE) {
            throw new IOException("Invalid IV header");
        }
        return iv;
    }

    private Cipher initCipher(int mode, SecretKey key, byte[] iv) throws GeneralSecurityException {
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(mode, key, ivSpec);
        return cipher;
    }

    private void transferStreams(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[4096];
        int read;
        while ((read = in.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
    }
}
