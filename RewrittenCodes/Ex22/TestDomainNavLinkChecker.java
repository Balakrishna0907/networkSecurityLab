public class TestDomainNavLinkChecker {
    public static void main(String[] args) {
        DomainNavLinkChecker checker = new DomainNavLinkChecker();
        try {
            checker.verifyDomainNavigationLinks("https://www.google.com/", 5, 5000, 4000);
        } catch (Exception e) {
            System.err.println("Navigation Link Check Failed: " + e.getMessage());
        }
    }
}
