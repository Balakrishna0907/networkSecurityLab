import java.io.*;
import java.net.*;

public class FileReceiverServer {
    private final ServerSocket serverSocket;
    private final int port;

    public FileReceiverServer(int port) throws IOException {
        this.port = port;
        this.serverSocket = new ServerSocket(port);
    }

    public void receiveFile() throws IOException {
        System.out.println("File Server listening on port " + port + "...");
        try (
            Socket socket = serverSocket.accept();
            DataInputStream dis = new DataInputStream(socket.getInputStream())
        ) {
            String fileName = dis.readUTF();
            long fileSize = dis.readLong();
            saveStreamToFile(dis, "received_" + fileName, fileSize);
            System.out.println("Saved: received_" + fileName + " (" + fileSize + " bytes)");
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

    private void saveStreamToFile(DataInputStream dis, String outputFileName, long fileSize) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(outputFileName)) {
            byte[] buffer = new byte[4096];
            int read;
            long remaining = fileSize;
            while (remaining > 0 && (read = dis.read(buffer, 0, (int) Math.min(buffer.length, remaining))) > 0) {
                fos.write(buffer, 0, read);
                remaining -= read;
            }
        }
    }
}
