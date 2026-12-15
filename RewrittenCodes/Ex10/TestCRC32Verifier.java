public class TestCRC32Verifier {
    public static void main(String[] args) {
        CRC32Verifier verifier = new CRC32Verifier();

        byte[] originalFrame = "FramePayload_Unit3".getBytes();
        long senderCRC = verifier.calculateCRC(originalFrame);
        System.out.printf("Transmitted CRC-32: 0x%08X%n", senderCRC);

        byte[] corruptedFrame = verifier.simulateBitError(originalFrame, 5, (byte) 0x01);
        long receiverCRC = verifier.calculateCRC(corruptedFrame);
        System.out.printf("Received CRC-32   : 0x%08X%n", receiverCRC);

        System.out.println("Frame Integrity   : " + verifier.verifyIntegrity(senderCRC, receiverCRC));
    }
}
