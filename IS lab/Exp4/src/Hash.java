import java.security.MessageDigest;

public class Hash {
    public static String getHash(String msg) throws Exception {

        MessageDigest md =
                MessageDigest.getInstance("SHA-256");

        byte[] hash = md.digest(msg.getBytes());

        StringBuilder sb = new StringBuilder();

        for(byte b : hash) {
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }

}
