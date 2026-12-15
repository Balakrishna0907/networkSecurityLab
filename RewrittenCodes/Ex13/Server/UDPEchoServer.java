import java.io.IOException;
import java.net.*;

public class UDPEchoServer {
    private final DatagramSocket socket;
    private final int port;

    public UDPEchoServer(int port) throws SocketException {
        this.port = port;
        this.socket = new DatagramSocket(port);
    }

    public void start() throws IOException {
        byte[] buffer = new byte[1024];
        System.out.println("UDP Echo Server running on port " + port + "...");

        while (true) {
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);
            handleRequest(request);
        }
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private void handleRequest(DatagramPacket request) throws IOException {
        String msg = new String(request.getData(), 0, request.getLength());
        System.out.println("Client [" + request.getAddress() + ":" + request.getPort() + "]: " + msg);
        sendEchoReply(msg, request.getAddress(), request.getPort());
    }

    private void sendEchoReply(String message, InetAddress clientAddr, int clientPort) throws IOException {
        byte[] replyBytes = ("ECHO: " + message).getBytes();
        DatagramPacket reply = new DatagramPacket(
            replyBytes, replyBytes.length, clientAddr, clientPort
        );
        socket.send(reply);
    }
}
