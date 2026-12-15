import java.util.zip.CRC32;

public class CRC32Verifier {
    public long calculateCRC(byte[] data) {
        CRC32 crc = new CRC32();
        crc.update(data);
        return crc.getValue();
    }

    public byte[] simulateBitError(byte[] frame, int byteIndex, byte bitMask) {
        byte[] corrupted = frame.clone();
        if (byteIndex >= 0 && byteIndex < corrupted.length) {
            corrupted[byteIndex] ^= bitMask;
        }
        return corrupted;
    }

    public String verifyIntegrity(long senderCRC, long receiverCRC) {
        return (senderCRC == receiverCRC) ? "VALID" : "CORRUPTED (DISCARD)";
    }
}
