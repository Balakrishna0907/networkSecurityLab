public class FramingStuffing {
    private static final String HDLC_FLAG = "01111110";

    public String bitStuff(String data) {
        StringBuilder stuffed = new StringBuilder();
        int onesCount = 0;
        for (char bit : data.toCharArray()) {
            stuffed.append(bit);
            if (bit == '1') {
                onesCount++;
                if (onesCount == 5) {
                    stuffed.append('0');
                    onesCount = 0;
                }
            } else {
                onesCount = 0;
            }
        }
        return wrapWithHdlcFlags(stuffed.toString());
    }

    public String byteStuff(String payload, char flag, char esc) {
        StringBuilder framed = new StringBuilder().append(flag);
        for (char c : payload.toCharArray()) {
            if (isControlCharacter(c, flag, esc)) {
                framed.append(esc);
            }
            framed.append(c);
        }
        return framed.append(flag).toString();
    }

    private String wrapWithHdlcFlags(String stuffedBits) {
        return HDLC_FLAG + " " + stuffedBits + " " + HDLC_FLAG;
    }

    private boolean isControlCharacter(char ch, char flag, char esc) {
        return ch == flag || ch == esc;
    }
}
