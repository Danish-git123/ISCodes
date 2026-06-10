import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class DESUtil {

    private static final String KEY = "12345678";

    public  String encrypt(String data) throws Exception {

        SecretKeySpec key =
                new SecretKeySpec(KEY.getBytes(), "DES");

        Cipher cipher = Cipher.getInstance("DES");

        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encrypted =
                cipher.doFinal(data.getBytes());

        return Base64.getEncoder()
                .encodeToString(encrypted);
    }

    public  String decrypt(String data) throws Exception {

        SecretKeySpec key =
                new SecretKeySpec(KEY.getBytes(), "DES");

        Cipher cipher = Cipher.getInstance("DES");

        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decoded =
                Base64.getDecoder().decode(data);

        return new String(cipher.doFinal(decoded));
    }
}