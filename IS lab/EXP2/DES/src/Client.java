import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        DataOutputStream dos =
                new DataOutputStream(s.getOutputStream());
        DESUtil d=new DESUtil();
        String encryptedMsg=d.encrypt("Hello world");
        System.out.println("Encrypted Msg is ->"+encryptedMsg);
        dos.writeUTF(encryptedMsg);

        dos.close();
        s.close();
    }
}