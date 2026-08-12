// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Encrypts a stored card number with the tenant's data-at-rest key.
package t9e0c03.ud658fc;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class CardVault {

    public byte[] encrypt(byte[] plaintext, byte[] keyBytes) throws GeneralSecurityException {
        SecretKeySpec key = new SecretKeySpec(keyBytes, "DES");
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        return cipher.doFinal(plaintext);
    }
}
