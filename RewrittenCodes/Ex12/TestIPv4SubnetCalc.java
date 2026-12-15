public class TestIPv4SubnetCalc {
    public static void main(String[] args) {
        IPv4SubnetCalc calculator = new IPv4SubnetCalc();
        String ipStr = "192.168.10.45";
        int prefix = 26;

        try {
            calculator.calculateAndDisplay(ipStr, prefix);
        } catch (Exception e) {
            System.err.println("Subnet Calculation Failed: " + e.getMessage());
        }
    }
}
