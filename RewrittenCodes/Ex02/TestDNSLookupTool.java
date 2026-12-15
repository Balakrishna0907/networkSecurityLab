import java.util.Scanner;

public class TestDNSLookupTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DNSLookupTool lookupTool = new DNSLookupTool();

        System.out.print("Enter Domain Name or IP Address: ");
        String input = sc.nextLine().trim();

        try {
            lookupTool.performLookup(input);
        } catch (Exception e) {
            System.err.println("DNS Resolution Failed: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
