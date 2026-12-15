public class TestSecureCompressedServer {
    public static void main(String[] args) {
        SecureCompressedServer server = null;
        try {
            server = new SecureCompressedServer(5050);
            server.prepareSampleFile(
                "secret_report.txt",
                "TOP SECRET NETWORK REPORT:\nAll nodes operational.\nEnd of transmission."
            );
            server.start();
        } catch (Exception e) {
            System.err.println("Secure Compressed Server Error: " + e.getMessage());
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
