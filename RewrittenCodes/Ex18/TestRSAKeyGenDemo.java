public class TestRSAKeyGenDemo {
    public static void main(String[] args) {
        RSAKeyGenDemo keyGenDemo = new RSAKeyGenDemo();
        try {
            keyGenDemo.generateAndSaveKeyPair(2048, "public_key.pem", "private_key.pem");
            System.out.println("RSA-2048 Key Pair successfully saved to public_key.pem and private_key.pem.");
        } catch (Exception e) {
            System.err.println("RSA Key Generation Failed: " + e.getMessage());
        }
    }
}
