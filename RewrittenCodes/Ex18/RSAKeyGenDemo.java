import java.io.*;
import java.security.*;
import java.util.Base64;

public class RSAKeyGenDemo {
    public void generateAndSaveKeyPair(int keySize, String publicKeyFile, String privateKeyFile)
            throws NoSuchAlgorithmException, IOException {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(keySize);
        KeyPair pair = keyGen.generateKeyPair();

        savePemKey(publicKeyFile, "PUBLIC KEY", pair.getPublic().getEncoded());
        savePemKey(privateKeyFile, "PRIVATE KEY", pair.getPrivate().getEncoded());
    }

    private void savePemKey(String fileName, String header, byte[] encoded) throws IOException {
        String base64 = formatAsMimeBase64(encoded);
        try (PrintWriter out = new PrintWriter(fileName)) {
            out.println("-----BEGIN " + header + "-----");
            out.println(base64);
            out.println("-----END " + header + "-----");
        }
    }

    private String formatAsMimeBase64(byte[] encoded) {
        return Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(encoded);
    }
}
