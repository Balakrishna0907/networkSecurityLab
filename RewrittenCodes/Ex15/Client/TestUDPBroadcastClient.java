public class TestUDPBroadcastClient {
    public static void main(String[] args) {
        UDPBroadcastClient client = null;
        try {
            client = new UDPBroadcastClient(6001);
            client.listen();
        } catch (Exception e) {
            System.err.println("UDP Broadcast Client Error: " + e.getMessage());
        } finally {
            if (client != null) {
                client.close();
            }
        }
    }
}
