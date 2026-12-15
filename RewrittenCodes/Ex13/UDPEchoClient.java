import java.io.IOException;
import java.net.*;

public class UDPEchoClient {
    private final DatagramSocket socket;
    private final InetAddress serverAddr;
    private final int serverPort;

    public UDPEchoClient(String host, int port) throws SocketException, UnknownHostException {
        this.socket = new DatagramSocket();
        this.serverAddr = InetAddress.getByName(host);
        this.serverPort = port;
    }

    public String sendAndReceive(String message) throws IOException {
        sendPacket(message.getBytes());
        return receivePacket();
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private void sendPacket(byte[] data) throws IOException {
        DatagramPacket packet = new DatagramPacket(data, data.length, serverAddr, serverPort);
        socket.send(packet);
    }

    private String receivePacket() throws IOException {
        byte[] buf = new byte[1024];
        DatagramPacket reply = new DatagramPacket(buf, buf.length);
        socket.receive(reply);
        return new String(reply.getData(), 0, reply.getLength());
    }
}
