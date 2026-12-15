import java.util.Scanner;

public class TestTCPClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TCPClient client = null;

        try {
            client = new TCPClient("127.0.0.1", 5000);
            System.out.println("Connected to Server. Type messages (type BYE to quit):");

            while (true) {
                String input = scanner.nextLine();
                client.sendMessage(input);
                if ("BYE".equalsIgnoreCase(input.trim())) {
                    break;
                }
                System.out.println(client.receiveReply());
            }
        } catch (Exception e) {
            System.err.println("TCP Client Error: " + e.getMessage());
        } finally {
            if (client != null) {
                client.close();
            }
            scanner.close();
        }
    }
}
