public class TestChecksumParityDemo {
    public static void main(String[] args) {
        ChecksumParityDemo detector = new ChecksumParityDemo();

        String frame = "1011001";
        System.out.println("Data: " + frame + " | Even Parity Bit: " + detector.computeEvenParity(frame));

        byte[] packet = "NetworkPacket".getBytes();
        int checksum = detector.computeInternetChecksum(packet);
        System.out.printf("16-bit Internet Checksum: 0x%04X%n", checksum);
    }
}
