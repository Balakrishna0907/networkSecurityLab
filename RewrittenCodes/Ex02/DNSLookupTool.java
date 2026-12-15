import java.io.IOException;
import java.net.InetAddress;

public class DNSLookupTool {
    public void performLookup(String input) throws IOException {
        InetAddress[] addresses = InetAddress.getAllByName(input);
        for (InetAddress addr : addresses) {
            printAddressDetails(addr);
        }
    }

    private void printAddressDetails(InetAddress addr) throws IOException {
        System.out.println("Host Name     : " + addr.getHostName());
        System.out.println("Canonical Name: " + addr.getCanonicalHostName());
        System.out.println("IP Address    : " + addr.getHostAddress());
        System.out.println("Reachable (2s): " + addr.isReachable(2000));
        System.out.println("-----------------------------------");
    }
}
