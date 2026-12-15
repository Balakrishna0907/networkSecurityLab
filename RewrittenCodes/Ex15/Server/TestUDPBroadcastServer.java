public class TestUDPBroadcastServer {
    public static void main(String[] args) {
        UDPBroadcastServer server = null;
        try {
            server = new UDPBroadcastServer("255.255.255.255", 6001, 2000);
            server.start();
        } catch (Exception e) {
            System.err.println("UDP Broadcast Server Error: " + e.getMessage());
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
