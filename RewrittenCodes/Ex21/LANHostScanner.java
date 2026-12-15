import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class LANHostScanner {
    private final int threadPoolSize;
    private final int timeoutMs;

    public LANHostScanner(int threadPoolSize, int timeoutMs) {
        this.threadPoolSize = threadPoolSize;
        this.timeoutMs = timeoutMs;
    }

    public void scanLocalSubnet() throws Exception {
        String subnet = getLocalSubnetPrefix();
        System.out.println("Scanning Local Subnet: " + subnet + "1 to " + subnet + "254 ...");

        ExecutorService executor = Executors.newFixedThreadPool(threadPoolSize);
        try {
            Map<String, Future<Boolean>> futures = submitScanTasks(executor, subnet);
            List<String> activeHosts = new ArrayList<>();
            List<String> inactiveHosts = new ArrayList<>();

            collectScanResults(futures, activeHosts, inactiveHosts);
            printScanReport(activeHosts, inactiveHosts);
        } finally {
            executor.shutdown();
        }
    }

    public String getLocalSubnetPrefix() throws SocketException {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface nif = interfaces.nextElement();
            if (!nif.isUp() || nif.isLoopback()) {
                continue;
            }
            Enumeration<InetAddress> addresses = nif.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress addr = addresses.nextElement();
                if (addr instanceof Inet4Address && addr.isSiteLocalAddress()) {
                    String ip = addr.getHostAddress();
                    return ip.substring(0, ip.lastIndexOf('.') + 1);
                }
            }
        }
        return "192.168.1.";
    }

    private Map<String, Future<Boolean>> submitScanTasks(ExecutorService executor, String subnet) {
        Map<String, Future<Boolean>> futures = new LinkedHashMap<>();
        for (int i = 1; i <= 254; i++) {
            final String hostIp = subnet + i;
            futures.put(hostIp, executor.submit(() -> isHostReachable(hostIp)));
        }
        return futures;
    }

    private boolean isHostReachable(String hostIp) {
        try {
            InetAddress inet = InetAddress.getByName(hostIp);
            return inet.isReachable(timeoutMs);
        } catch (Exception e) {
            return false;
        }
    }

    private void collectScanResults(
            Map<String, Future<Boolean>> futures,
            List<String> activeHosts,
            List<String> inactiveHosts) throws Exception {
        for (Map.Entry<String, Future<Boolean>> entry : futures.entrySet()) {
            String ip = entry.getKey();
            if (entry.getValue().get()) {
                String hostName = InetAddress.getByName(ip).getHostName();
                activeHosts.add(ip + " (" + hostName + ")");
            } else {
                inactiveHosts.add(ip);
            }
        }
    }

    private void printScanReport(List<String> activeHosts, List<String> inactiveHosts) {
        System.out.println("\n=== ACTIVE LAN HOSTS (" + activeHosts.size() + ") ===");
        activeHosts.forEach(h -> System.out.println("[ONLINE]  " + h));

        System.out.println("\n=== INACTIVE / UNREACHABLE LAN HOSTS (" + inactiveHosts.size() + ") ===");
        System.out.println("Sample Inactive IPs: " + inactiveHosts.subList(0, Math.min(10, inactiveHosts.size())) + " ...");
    }
}
