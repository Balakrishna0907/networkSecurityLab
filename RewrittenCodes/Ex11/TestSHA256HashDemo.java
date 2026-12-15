import java.io.File;
import java.util.Scanner;

public class TestSHA256HashDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SHA256HashDemo hasher = new SHA256HashDemo();

        try {
            System.out.println("1. Hash String   2. Hash File");
            int choice = Integer.parseInt(sc.nextLine().trim());

            if (choice == 1) {
                System.out.print("Enter text: ");
                String text = sc.nextLine();
                System.out.println("SHA-256: " + hasher.hashString(text));
            } else if (choice == 2) {
                System.out.print("Enter file path: ");
                File f = new File(sc.nextLine().trim());
                System.out.println("SHA-256: " + hasher.hashFile(f));
            } else {
                System.err.println("Invalid option selected.");
            }
        } catch (Exception e) {
            System.err.println("Hashing Failed: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
