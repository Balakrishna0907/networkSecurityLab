import java.net.*;
import java.util.*;

public class NetInterfaceInfo {
    public void displayActiveInterfaces() throws SocketException {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface nif = interfaces.nextElement();
            if (!nif.isUp()) continue;

            System.out.println("Interface: " + nif.getName() + " (" + nif.getDisplayName() + ")");

            String macAddress = formatMacAddress(nif.getHardwareAddress());
            if (macAddress != null) {
                System.out.println("  MAC Address: " + macAddress);
            }

            printIpAddresses(nif.getInetAddresses());
        }
    }

    private String formatMacAddress(byte[] mac) {
        if (mac == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mac.length; i++) {
            sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? ":" : ""));
        }
        return sb.toString();
    }

    private void printIpAddresses(Enumeration<InetAddress> addresses) {
        while (addresses.hasMoreElements()) {
            InetAddress addr = addresses.nextElement();
            System.out.println("  IP Address : " + addr.getHostAddress());
        }
    }
}
