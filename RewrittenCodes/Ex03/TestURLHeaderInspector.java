public class TestURLHeaderInspector {
    public static void main(String[] args) {
        URLHeaderInspector inspector = new URLHeaderInspector();
        try {
            inspector.inspect("https://www.google.com/");
        } catch (Exception e) {
            System.err.println("URL Inspection Failed: " + e.getMessage());
        }
    }
}
