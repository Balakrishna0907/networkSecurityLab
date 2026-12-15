public class TestUDPTimeServer {
    public static void main(String[] args) {
        UDPTimeServer server = null;
        try {
            server = new UDPTimeServer(6002);
            server.start();
        } catch (Exception e) {
            System.err.println("UDP Time Server Error: " + e.getMessage());
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
