import java.io.*;
import java.net.*;

public class Client {
//    client encrypts

    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        DataOutputStream dos =
                new DataOutputStream(s.getOutputStream());
        String msg="Hello Server";
        String encryptedmsg = Cipher.encrypt(msg, 3);
        System.out.println("Encrypted Msg->"+encryptedmsg);

        dos.writeUTF(encryptedmsg);

        dos.close();
        s.close();
    }
}