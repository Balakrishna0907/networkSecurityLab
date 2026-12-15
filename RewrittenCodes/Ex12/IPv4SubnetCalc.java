import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPv4SubnetCalc {
    public void calculateAndDisplay(String ipStr, int prefix) throws UnknownHostException {
        int ip = ipToInt(ipStr);
        int mask = 0xFFFFFFFF << (32 - prefix);
        int network = ip & mask;
        int broadcast = network | ~mask;
        int usableHosts = (int) Math.pow(2, 32 - prefix) - 2;

        System.out.println("IP / CIDR        : " + ipStr + "/" + prefix);
        System.out.println("Subnet Mask      : " + intToIp(mask));
        System.out.println("Network Address  : " + intToIp(network));
        System.out.println("Broadcast Address: " + intToIp(broadcast));
        System.out.println("Usable Host Range: " + intToIp(network + 1) + " - " + intToIp(broadcast - 1));
        System.out.println("Total Usable IPs : " + usableHosts);
    }

    public String intToIp(int ip) {
        return ((ip >> 24) & 0xFF) + "." +
               ((ip >> 16) & 0xFF) + "." +
               ((ip >> 8) & 0xFF) + "." +
               (ip & 0xFF);
    }

    private int ipToInt(String ipStr) throws UnknownHostException {
        byte[] bytes = InetAddress.getByName(ipStr).getAddress();
        return ((bytes[0] & 0xFF) << 24) |
               ((bytes[1] & 0xFF) << 16) |
               ((bytes[2] & 0xFF) << 8)  |
               (bytes[3] & 0xFF);
    }
}
