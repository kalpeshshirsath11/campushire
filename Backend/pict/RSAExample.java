import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import javax.crypto.Cipher;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

public class RSAExample {

    private static final String TRANSFORMATION = "RSA/ECB/OAEPPadding";

    private static final OAEPParameterSpec OAEP_PARAMS =
            new OAEPParameterSpec(
                    "SHA-256",
                    "MGF1",
                    MGF1ParameterSpec.SHA256,
                    PSource.PSpecified.DEFAULT
            );

    public static void main(String[] args) {
        try {
            // 1. Generate an RSA key pair (public key + private key).
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();

            PublicKey publicKey = keyPair.getPublic();
            PrivateKey privateKey = keyPair.getPrivate();

            // 2. Original message.
            String originalMessage = "Hello! This message is protected using RSA encryption.";
            System.out.println("Original message: " + originalMessage);

            // 3. Encrypt the message using the public key.
            Cipher encryptCipher = Cipher.getInstance(TRANSFORMATION);
            encryptCipher.init(Cipher.ENCRYPT_MODE, publicKey, OAEP_PARAMS);
            byte[] encryptedBytes = encryptCipher.doFinal(
                    originalMessage.getBytes(StandardCharsets.UTF_8)
            );

            String encryptedMessage = Base64.getEncoder().encodeToString(encryptedBytes);
            System.out.println("\\nEncrypted message (Base64): " + encryptedMessage);

            // 4. Decrypt the message using the private key.
            Cipher decryptCipher = Cipher.getInstance(TRANSFORMATION);
            decryptCipher.init(Cipher.DECRYPT_MODE, privateKey, OAEP_PARAMS);
            byte[] decryptedBytes = decryptCipher.doFinal(encryptedBytes);

            String decryptedMessage = new String(decryptedBytes, StandardCharsets.UTF_8);
            System.out.println("\\nDecrypted message: " + decryptedMessage);

        } catch (Exception e) {
            System.err.println("RSA operation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
