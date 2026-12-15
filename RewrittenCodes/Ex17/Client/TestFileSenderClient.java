import java.io.File;
import java.util.Scanner;

public class TestFileSenderClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileSenderClient client = new FileSenderClient("127.0.0.1", 5001);

        try {
            System.out.print("Enter file path to send: ");
            File file = new File(sc.nextLine());

            if (!file.exists()) {
                System.out.println("File not found.");
                return;
            }

            client.sendFile(file);
            System.out.println("File transmitted successfully.");
        } catch (Exception e) {
            System.err.println("File Sender Client Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
