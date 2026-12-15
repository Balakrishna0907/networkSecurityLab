import java.io.IOException;
import java.net.*;

public class UDPTimeClient {
    private final DatagramSocket socket;
    private final InetAddress serverAddr;
    private final int serverPort;

    public UDPTimeClient(String host, int port, int timeoutMs) throws SocketException, UnknownHostException {
        this.socket = new DatagramSocket();
        this.socket.setSoTimeout(timeoutMs);
        this.serverAddr = InetAddress.getByName(host);
        this.serverPort = port;
    }

    public void requestTimeAndMeasureRTT() throws IOException {
        long start = System.nanoTime();
        sendTimeRequest();
        String serverTimestamp = receiveTimestamp();
        long rttMicros = (System.nanoTime() - start) / 1000;

        System.out.println("Server Timestamp: " + serverTimestamp);
        System.out.println("Round-Trip Time (RTT): " + rttMicros + " us");
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private void sendTimeRequest() throws IOException {
        byte[] reqData = "TIME_REQ".getBytes();
        DatagramPacket reqPacket = new DatagramPacket(reqData, reqData.length, serverAddr, serverPort);
        socket.send(reqPacket);
    }

    private String receiveTimestamp() throws IOException {
        byte[] respBuf = new byte[1024];
        DatagramPacket resp = new DatagramPacket(respBuf, respBuf.length);
        socket.receive(resp);
        return new String(resp.getData(), 0, resp.getLength());
    }
}
