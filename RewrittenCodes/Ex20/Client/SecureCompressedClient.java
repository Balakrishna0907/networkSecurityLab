import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.GeneralSecurityException;
import java.util.zip.GZIPInputStream;

public class SecureCompressedClient {
    private static final byte[] KEY_BYTES = "SecNetLab2026Key".getBytes(StandardCharsets.UTF_8);
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int IV_SIZE = 16;

    private final String host;
    private final int port;

    public SecureCompressedClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void requestAndSaveFile(String targetFile) throws Exception {
        try (
            Socket socket = new Socket(host, port);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            DataInputStream dis = new DataInputStream(socket.getInputStream())
        ) {
            dos.writeUTF(targetFile);
            if (!dis.readBoolean()) {
                System.out.println("Server Error: File not found.");
                return;
            }

            byte[] iv = new byte[IV_SIZE];
            dis.readFully(iv);
            int length = dis.readInt();
            byte[] encryptedPayload = new byte[length];
            dis.readFully(encryptedPayload);

            byte[] compressedData = decryptBytes(encryptedPayload, iv);
            byte[] plainBytes = decompressBytes(compressedData);

            Files.write(new File("client_" + targetFile).toPath(), plainBytes);
            System.out.println("--- Decrypted & Decompressed Content ---");
            System.out.println(new String(plainBytes, StandardCharsets.UTF_8));
        }
    }

    private byte[] decryptBytes(byte[] encryptedBytes, byte[] iv) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(KEY_BYTES, "AES"), new IvParameterSpec(iv));
        return cipher.doFinal(encryptedBytes);
    }

    private byte[] decompressBytes(byte[] compressedData) throws IOException {
        ByteArrayOutputStream decompressedOut = new ByteArrayOutputStream();
        try (GZIPInputStream gzis = new GZIPInputStream(new ByteArrayInputStream(compressedData))) {
            byte[] buf = new byte[1024];
            int r;
            while ((r = gzis.read(buf)) != -1) {
                decompressedOut.write(buf, 0, r);
            }
        }
        return decompressedOut.toByteArray();
    }
}
