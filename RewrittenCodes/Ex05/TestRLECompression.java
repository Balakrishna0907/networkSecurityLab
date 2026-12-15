public class TestRLECompression {
    public static void main(String[] args) {
        RLECompression rle = new RLECompression();
        String data = "AAAAABBBCCCCCCDD";

        String comp = rle.compress(data);
        String decomp = rle.decompress(comp);

        System.out.println("Original    : " + data + " (Length: " + data.length() + ")");
        System.out.println("Compressed  : " + comp + " (Length: " + comp.length() + ")");
        System.out.println("Decompressed: " + decomp);
    }
}
