import java.io.*;
import java.net.*;

public class FileSenderClient {
    private final String host;
    private final int port;

    public FileSenderClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void sendFile(File file) throws IOException {
        if (!file.exists() || !file.isFile()) {
            throw new FileNotFoundException("Invalid file: " + file.getPath());
        }

        try (
            Socket socket = new Socket(host, port);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            FileInputStream fis = new FileInputStream(file)
        ) {
            dos.writeUTF(file.getName());
            dos.writeLong(file.length());
            transferFileBytes(fis, dos);
            dos.flush();
        }
    }

    private void transferFileBytes(FileInputStream fis, DataOutputStream dos) throws IOException {
        byte[] buffer = new byte[4096];
        int read;
        while ((read = fis.read(buffer)) > 0) {
            dos.write(buffer, 0, read);
        }
    }
}
