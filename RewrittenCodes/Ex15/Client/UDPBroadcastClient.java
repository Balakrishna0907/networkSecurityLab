import java.io.IOException;
import java.net.*;

public class UDPBroadcastClient {
    private final DatagramSocket socket;
    private final int port;

    public UDPBroadcastClient(int port) throws SocketException {
        this.port = port;
        this.socket = new DatagramSocket(null);
        this.socket.setReuseAddress(true);
        this.socket.bind(new InetSocketAddress(port));
    }

    public void listen() throws IOException {
        byte[] buffer = new byte[1024];
        System.out.println("Listening for UDP Broadcasts on port " + port + "...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            displayPacket(packet);
        }
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private void displayPacket(DatagramPacket packet) {
        String received = new String(packet.getData(), 0, packet.getLength());
        System.out.println("From " + packet.getAddress() + " -> " + received);
    }
}
