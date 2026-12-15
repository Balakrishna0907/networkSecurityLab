public class TestLANHostScanner {
    public static void main(String[] args) {
        LANHostScanner scanner = new LANHostScanner(50, 300);
        try {
            scanner.scanLocalSubnet();
        } catch (Exception e) {
            System.err.println("LAN Host Scan Failed: " + e.getMessage());
        }
    }
}
