import java.util.Scanner;

public class TestUDPEchoClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UDPEchoClient client = null;

        try {
            client = new UDPEchoClient("127.0.0.1", 6000);
            System.out.println("Enter UDP message (type EXIT to quit):");

            while (true) {
                String msg = sc.nextLine();
                if ("EXIT".equalsIgnoreCase(msg)) {
                    break;
                }
                String response = client.sendAndReceive(msg);
                System.out.println(response);
            }
        } catch (Exception e) {
            System.err.println("UDP Client Error: " + e.getMessage());
        } finally {
            if (client != null) {
                client.close();
            }
            sc.close();
        }
    }
}
