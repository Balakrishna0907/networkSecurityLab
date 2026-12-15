public class TestSecureCompressedClient {
    public static void main(String[] args) {
        SecureCompressedClient client = new SecureCompressedClient("127.0.0.1", 5050);
        try {
            client.requestAndSaveFile("secret_report.txt");
        } catch (Exception e) {
            System.err.println("Secure Compressed Client Error: " + e.getMessage());
        }
    }
}
