public class TestUDPTimeClient {
    public static void main(String[] args) {
        UDPTimeClient client = null;
        try {
            client = new UDPTimeClient("127.0.0.1", 6002, 3000);
            client.requestTimeAndMeasureRTT();
        } catch (Exception e) {
            System.err.println("UDP Time Client Error: " + e.getMessage());
        } finally {
            if (client != null) {
                client.close();
            }
        }
    }
}
