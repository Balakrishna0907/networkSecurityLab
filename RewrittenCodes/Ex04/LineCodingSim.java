public class LineCodingSim {
    public void simulate(String bits) {
        validateBitStream(bits);

        String nrzL = encodeNrzL(bits);
        String manchester = encodeManchester(bits);

        System.out.println("\n=== Digital Line Coding Output ===");
        System.out.println("Input Bits : " + bits);
        System.out.println("NRZ-L      : " + nrzL);
        System.out.println("Manchester : " + manchester);
    }

    private void validateBitStream(String bits) {
        for (char bit : bits.toCharArray()) {
            if (bit != '0' && bit != '1') {
                throw new IllegalArgumentException(
                    "Invalid character detected: '" + bit + "'. Enter only 0s and 1s."
                );
            }
        }
    }

    private String encodeNrzL(String bits) {
        StringBuilder nrzL = new StringBuilder();
        for (char bit : bits.toCharArray()) {
            nrzL.append(bit == '1' ? "[+V] " : "[-V] ");
        }
        return nrzL.toString();
    }

    private String encodeManchester(String bits) {
        StringBuilder manchester = new StringBuilder();
        for (char bit : bits.toCharArray()) {
            manchester.append(bit == '1' ? "[-V -> +V] " : "[+V -> -V] ");
        }
        return manchester.toString();
    }
}
