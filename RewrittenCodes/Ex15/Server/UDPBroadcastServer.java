import java.io.IOException;
import java.net.*;

public class UDPBroadcastServer {
    private final DatagramSocket socket;
    private final InetAddress broadcastAddr;
    private final int port;
    private final long intervalMs;

    public UDPBroadcastServer(String broadcastIp, int port, long intervalMs)
            throws SocketException, UnknownHostException {
        this.socket = new DatagramSocket();
        this.socket.setBroadcast(true);
        this.broadcastAddr = InetAddress.getByName(broadcastIp);
        this.port = port;
        this.intervalMs = intervalMs;
    }

    public void start() throws IOException, InterruptedException {
        int seq = 1;
        System.out.println("Broadcasting packets to " + broadcastAddr.getHostAddress() + ":" + port + "...");

        while (true) {
            String message = "BEACON_PKT #" + seq++;
            sendBroadcast(message);
            System.out.println("Sent: " + message);
            Thread.sleep(intervalMs);
        }
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private void sendBroadcast(String message) throws IOException {
        byte[] buffer = message.getBytes();
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, broadcastAddr, port);
        socket.send(packet);
    }
}
