import java.io.*;
import java.net.*;

public class MultiClientTCPServer {
    private final ServerSocket serverSocket;
    private final int port;

    public MultiClientTCPServer(int port) throws IOException {
        this.port = port;
        this.serverSocket = new ServerSocket(port);
    }

    public void start() throws IOException {
        System.out.println("TCP Multi-Threaded Server started on port " + port + "...");
        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("New client connected: " + clientSocket.getInetAddress());
            new Thread(new ClientHandler(clientSocket)).start();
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

    private static class ClientHandler implements Runnable {
        private final Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                Socket clientSocket = this.socket;
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
            ) {
                String line;
                while ((line = in.readLine()) != null) {
                    if ("BYE".equalsIgnoreCase(line.trim())) {
                        break;
                    }
                    System.out.println("Received [" + clientSocket.getPort() + "]: " + line);
                    out.println("SERVER ECHO: " + line.toUpperCase());
                }
            } catch (IOException e) {
                System.err.println("Client disconnected abruptly.");
            }
        }
    }
}
