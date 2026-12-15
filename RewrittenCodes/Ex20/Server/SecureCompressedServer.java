import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.*;
import java.util.zip.GZIPOutputStream;

public class SecureCompressedServer {
    private static final byte[] KEY_BYTES = "SecNetLab2026Key".getBytes(StandardCharsets.UTF_8);
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int IV_SIZE = 16;

    private final ServerSocket serverSocket;
    private final int port;

    public SecureCompressedServer(int port) throws IOException {
        this.port = port;
        this.serverSocket = new ServerSocket(port);
    }

    public void prepareSampleFile(String fileName, String content) throws IOException {
        Files.write(new File(fileName).toPath(), content.getBytes(StandardCharsets.UTF_8));
    }

    public void start() throws Exception {
        System.out.println("Secure Compressed File Server listening on port " + port + "...");
        while (true) {
            try (Socket socket = serverSocket.accept()) {
                handleClient(socket);
            }
        }
    }

    public void close() {
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing server socket: " + e.getMessage());
        }
    }

    private void handleClient(Socket socket) throws Exception {
        try (
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream())
        ) {
            String requestedFile = dis.readUTF();
            File file = new File(requestedFile);
            if (!file.exists()) {
                dos.writeBoolean(false);
                return;
            }
            dos.writeBoolean(true);

            byte[] rawBytes = Files.readAllBytes(file.toPath());
            byte[] compressedData = compressBytes(rawBytes);

            byte[] iv = generateRandomIv();
            byte[] encryptedPayload = encryptBytes(compressedData, iv);

            dos.write(iv);
            dos.writeInt(encryptedPayload.length);
            dos.write(encryptedPayload);
            dos.flush();
            System.out.println("Sent encrypted-compressed file: " + requestedFile);
        }
    }

    private byte[] compressBytes(byte[] data) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (GZIPOutputStream gzos = new GZIPOutputStream(baos)) {
            gzos.write(data);
        }
        return baos.toByteArray();
    }

    private byte[] generateRandomIv() {
        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);
        return iv;
    }

    private byte[] encryptBytes(byte[] plainBytes, byte[] iv) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(KEY_BYTES, "AES"), new IvParameterSpec(iv));
        return cipher.doFinal(plainBytes);
    }
}
