public class TestUDPEchoServer {
    public static void main(String[] args) {
        UDPEchoServer server = null;
        try {
            server = new UDPEchoServer(6000);
            server.start();
        } catch (Exception e) {
            System.err.println("UDP Echo Server Error: " + e.getMessage());
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
