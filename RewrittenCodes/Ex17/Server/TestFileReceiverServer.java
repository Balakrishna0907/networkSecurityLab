public class TestFileReceiverServer {
    public static void main(String[] args) {
        FileReceiverServer server = null;
        try {
            server = new FileReceiverServer(5001);
            server.receiveFile();
        } catch (Exception e) {
            System.err.println("File Receiver Server Error: " + e.getMessage());
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
