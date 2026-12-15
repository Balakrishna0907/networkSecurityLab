import java.net.SocketException;

public class TestNetInterfaceInfo {
    public static void main(String[] args) {
        NetInterfaceInfo netInfo = new NetInterfaceInfo();
        try {
            netInfo.displayActiveInterfaces();
        } catch (SocketException e) {
            System.err.println("Error retrieving network interfaces: " + e.getMessage());
        }
    }
}
