import java.io.IOException;
import java.net.*;
import java.util.*;

public class URLHeaderInspector {
    public void inspect(String urlString) throws IOException {
        URL url = URI.create(urlString).toURL()
        printUrlComponents(url);
        printHttpHeaders(url);
    }

    private void printUrlComponents(URL url) {
        System.out.println("=== URL Component Breakdown ===");
        System.out.println("Protocol     : " + url.getProtocol());
        System.out.println("Host         : " + url.getHost());
        System.out.println("Explicit Port: " + url.getPort());
        System.out.println("Default Port : " + url.getDefaultPort());
        System.out.println("Path         : " + url.getPath());
        System.out.println("Query        : " + url.getQuery());
    }

    private void printHttpHeaders(URL url) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        try {
            conn.setRequestMethod("HEAD");
            conn.setConnectTimeout(5000);
            System.out.println("\nHTTP Response Code: " + conn.getResponseCode());
            System.out.println("=== HTTP Response Headers ===");
            for (Map.Entry<String, List<String>> header : conn.getHeaderFields().entrySet()) {
                System.out.println(header.getKey() + ": " + header.getValue());
            }
        } finally {
            conn.disconnect();
        }
    }
}
