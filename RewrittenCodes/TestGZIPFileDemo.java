import java.io.File;
import java.io.IOException;

public class TestGZIPFileDemo {
    public static void main(String[] args) {
        GZIPFileDemo gzipDemo = new GZIPFileDemo();

        File original = new File("sample_data.txt");
        File compressed = new File("sample_data.txt.gz");
        File decompressed = new File("restored_sample_data.txt");

        try {
            gzipDemo.createSampleFile(original, 500);
            gzipDemo.compressGzip(original, compressed);
            gzipDemo.decompressGzip(compressed, decompressed);
            gzipDemo.printCompressionStats(original, compressed);
        } catch (IOException e) {
            System.err.println("GZIP File Operation Failed: " + e.getMessage());
        }
    }
}
