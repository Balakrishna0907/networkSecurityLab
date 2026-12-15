public class RLECompression {
    public String compress(String input) {
        StringBuilder encoded = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            char ch = input.charAt(i);
            int count = countConsecutiveChars(input, i, ch);
            encoded.append(ch).append(count);
            i += count;
        }
        return encoded.toString();
    }

    public String decompress(String encoded) {
        StringBuilder decoded = new StringBuilder();
        for (int i = 0; i < encoded.length(); i += 2) {
            char ch = encoded.charAt(i);
            int count = Character.getNumericValue(encoded.charAt(i + 1));
            appendRepeatedChars(decoded, ch, count);
        }
        return decoded.toString();
    }

    private int countConsecutiveChars(String input, int startIndex, char target) {
        int count = 1;
        while (startIndex + count < input.length() && input.charAt(startIndex + count) == target) {
            count++;
        }
        return count;
    }

    private void appendRepeatedChars(StringBuilder buffer, char ch, int count) {
        for (int j = 0; j < count; j++) {
            buffer.append(ch);
        }
    }
}
