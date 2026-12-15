import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

public class DomainNavLinkChecker {
    private static final String USER_AGENT = "Mozilla/5.0 (SecNetLab JDK8 LinkChecker)";

    public void verifyDomainNavigationLinks(
            String baseUrlString, int maxLinks, int fetchTimeoutMs, int checkTimeoutMs) throws IOException {
        URL baseUrl = new URL(baseUrlString);
        String targetDomain = baseUrl.getHost().replaceFirst("^www\\.", "");

        System.out.println("Fetching homepage from: " + baseUrlString + " ...");
        String htmlBody = fetchHtml(baseUrlString, fetchTimeoutMs);

        Set<String> navLinks = extractNavigationLinks(baseUrl, targetDomain, htmlBody, maxLinks);
        System.out.println("\n=== Verifying Top " + navLinks.size() + " Navigation Links on " + targetDomain + " ===");

        int count = 1;
        for (String link : navLinks) {
            System.out.print(count++ + ". " + link + "  -->  ");
            checkUrlStatus(link, checkTimeoutMs);
        }
    }

    public String fetchHtml(String urlString, int timeoutMs) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", USER_AGENT);
        conn.setConnectTimeout(timeoutMs);
        conn.setReadTimeout(timeoutMs);

        StringBuilder html = new StringBuilder();
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                html.append(line).append("\n");
            }
        } finally {
            conn.disconnect();
        }
        return html.toString();
    }

    public void checkUrlStatus(String targetUrl, int timeoutMs) {
        HttpURLConnection conn = null;
        try {
            conn = openConfiguredConnection(targetUrl, "HEAD", timeoutMs);
            int statusCode = conn.getResponseCode();

            if (statusCode == HttpURLConnection.HTTP_BAD_METHOD) {
                conn.disconnect();
                conn = openConfiguredConnection(targetUrl, "GET", timeoutMs);
                statusCode = conn.getResponseCode();
            }

            printHttpResult(statusCode);
        } catch (SocketTimeoutException e) {
            System.out.println("TIMED OUT (Exceeded " + timeoutMs + " ms)");
        } catch (Exception e) {
            System.out.println("FAILED (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")");
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    private Set<String> extractNavigationLinks(
            URL baseUrl, String targetDomain, String htmlBody, int maxLinks) {
        Pattern linkPattern = Pattern.compile("<a\\s+[^>]*href=[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE);
        Matcher matcher = linkPattern.matcher(htmlBody);
        Set<String> navLinks = new LinkedHashSet<>();
        String baseUrlString = baseUrl.toString();

        while (matcher.find() && navLinks.size() < maxLinks) {
            String rawHref = matcher.group(1).trim();
            if (rawHref.contains("#")) {
                rawHref = rawHref.substring(0, rawHref.indexOf('#'));
            }
            if (isIgnorableHref(rawHref)) {
                continue;
            }
            try {
                URL resolvedUrl = new URL(baseUrl, rawHref);
                String fullUrl = resolvedUrl.toString();
                if (fullUrl.contains(targetDomain)
                        && !fullUrl.equals(baseUrlString)
                        && !fullUrl.equals(baseUrlString + "/")) {
                    navLinks.add(fullUrl);
                }
            } catch (MalformedURLException ignored) {
            }
        }
        return navLinks;
    }

    private boolean isIgnorableHref(String rawHref) {
        return rawHref.isEmpty()
                || rawHref.startsWith("mailto:")
                || rawHref.startsWith("tel:")
                || rawHref.startsWith("javascript:");
    }

    private HttpURLConnection openConfiguredConnection(String targetUrl, String method, int timeoutMs)
            throws IOException {
        HttpURLConnection conn = (HttpURLConnection) new URL(targetUrl).openConnection();
        conn.setRequestMethod(method);
        conn.setRequestProperty("User-Agent", USER_AGENT);
        conn.setConnectTimeout(timeoutMs);
        conn.setReadTimeout(timeoutMs);
        return conn;
    }

    private void printHttpResult(int statusCode) {
        if (statusCode >= 200 && statusCode < 400) {
            System.out.println("REACHABLE (HTTP " + statusCode + ")");
        } else {
            System.out.println("UNREACHABLE / ERROR (HTTP " + statusCode + ")");
        }
    }
}
```[span_0](start_span)[span_0](end_span)

Compile and run with:
```bash
javac TestDomainNavLinkChecker.java DomainNavLinkChecker.java && java TestDomainNavLinkChecker
  
