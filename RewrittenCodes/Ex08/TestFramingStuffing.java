public class TestFramingStuffing {
    public static void main(String[] args) {
        FramingStuffing framing = new FramingStuffing();

        String rawBits = "0111111011111010";
        System.out.println("Original Bits : " + rawBits);
        System.out.println("Bit Stuffed   : " + framing.bitStuff(rawBits));

        String rawText = "HELLO$WORLD\\END";
        System.out.println("\nOriginal Text : " + rawText);
        System.out.println("Byte Stuffed  : " + framing.byteStuff(rawText, '$', '\\'));
    }
}
