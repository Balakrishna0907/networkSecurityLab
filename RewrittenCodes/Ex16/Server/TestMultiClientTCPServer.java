public class TestMultiClientTCPServer {
    public static void main(String[] args) {
        MultiClientTCPServer server = null;
        try {
            server = new MultiClientTCPServer(5000);
            server.start();
        } catch (Exception e) {
            System.err.println("TCP Server Error: " + e.getMessage());
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
