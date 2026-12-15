import java.io.IOException;
import java.net.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class UDPTimeServer {
    private final DatagramSocket socket;
    private final int port;

    public UDPTimeServer(int port) throws SocketException {
        this.port = port;
        this.socket = new DatagramSocket(port);
    }

    public void start() throws IOException {
        byte[] buf = new byte[1024];
        System.out.println("UDP Time Server active on port " + port + "...");

        while (true) {
            DatagramPacket req = new DatagramPacket(buf, buf.length);
            socket.receive(req);
            sendTimestampReply(req.getAddress(), req.getPort());
        }
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private void sendTimestampReply(InetAddress clientAddr, int clientPort) throws IOException {
        String timestamp = getFormattedTimestamp();
        byte[] respBytes = timestamp.getBytes();
        DatagramPacket reply = new DatagramPacket(
            respBytes, respBytes.length, clientAddr, clientPort
        );
        socket.send(reply);
    }

    private String getFormattedTimestamp() {
        return ZonedDateTime.now().format(DateTimeFormatter.RFC_1123_DATE_TIME);
    }
}
