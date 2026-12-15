import java.io.*;
import java.util.zip.*;

public class GZIPFileDemo {
    public void createSampleFile(File file, int lineCount) throws IOException {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (int i = 0; i < lineCount; i++) {
                pw.println("Data Communication and Networks Lab GZIP Test Line " + i);
            }
        }
    }

    public void compressGzip(File source, File target) throws IOException {
        try (
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(target);
            GZIPOutputStream gzos = new GZIPOutputStream(fos)
        ) {
            transferStreams(fis, gzos);
        }
    }

    public void decompressGzip(File source, File target) throws IOException {
        try (
            FileInputStream fis = new FileInputStream(source);
            GZIPInputStream gzis = new GZIPInputStream(fis);
            FileOutputStream fos = new FileOutputStream(target)
        ) {
            transferStreams(gzis, fos);
        }
    }

    public void printCompressionStats(File original, File compressed) {
        System.out.printf(
            "Original: %d bytes | Compressed: %d bytes | Ratio: %.2fx%n",
            original.length(), compressed.length(),
            (double) original.length() / compressed.length()
        );
    }

    private void transferStreams(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[4096];
        int len;
        while ((len = in.read(buffer)) > 0) {
            out.write(buffer, 0, len);
        }
    }
}
