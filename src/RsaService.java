import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class RsaService {

    private KeyPair keyPair;

    public RsaService() {
        generateKeyPair();
    }

    public void generateKeyPair() {
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            keyPair = generator.generateKeyPair();
        } catch (Exception e) {
            throw new RuntimeException("Nepavyko sugeneruoti RSA raktų: " + e.getMessage(), e);
        }
    }

    public String encrypt(String plaintext) {
        if (plaintext == null || plaintext.isEmpty()) {
            throw new IllegalArgumentException("Šifruojamas tekstas negali būti tuščias.");
        }

        try {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPublic());

            byte[] encrypted = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("Šifravimo klaida: " + e.getMessage(), e);
        }
    }

    public String decrypt(String ciphertextBase64) {
        if (ciphertextBase64 == null || ciphertextBase64.trim().isEmpty()) {
            throw new IllegalArgumentException("Dešifruojamas tekstas negali būti tuščias.");
        }

        try {
            byte[] encryptedBytes = Base64.getDecoder().decode(ciphertextBase64.trim());

            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.DECRYPT_MODE, keyPair.getPrivate());

            byte[] decrypted = cipher.doFinal(encryptedBytes);
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Neteisingas Base64 šifrotekstas.");
        } catch (Exception e) {
            throw new RuntimeException("Dešifravimo klaida: " + e.getMessage(), e);
        }
    }

    public String getPublicKeyInfo() {
        if (keyPair == null) {
            return "Raktai nesugeneruoti.";
        }

        String encoded = Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
        return "Viešasis raktas (Base64):\n" + encoded;
    }
}