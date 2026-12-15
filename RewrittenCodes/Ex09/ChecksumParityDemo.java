public class ChecksumParityDemo {
    public char computeEvenParity(String bits) {
        long ones = countSetBits(bits);
        return (ones % 2 == 0) ? '0' : '1';
    }

    public int computeInternetChecksum(byte[] data) {
        int sum = 0;
        for (int i = 0; i < data.length; i += 2) {
            int word = extract16BitWord(data, i);
            sum = addWithEndAroundCarry(sum, word);
        }
        return ~sum & 0xFFFF;
    }

    private long countSetBits(String bits) {
        return bits.chars().filter(c -> c == '1').count();
    }

    private int extract16BitWord(byte[] data, int index) {
        int highByte = (data[index] & 0xFF) << 8;
        int lowByte = (index + 1 < data.length) ? (data[index + 1] & 0xFF) : 0;
        return highByte + lowByte;
    }

    private int addWithEndAroundCarry(int currentSum, int word) {
        int sum = currentSum + word;
        if ((sum & 0xFFFF0000) != 0) {
            sum = (sum & 0xFFFF) + 1;
        }
        return sum;
    }
}
