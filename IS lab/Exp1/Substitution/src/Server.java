import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started...");

        Socket s = ss.accept();
        System.out.println("Client Connected");

        DataInputStream dis = new DataInputStream(s.getInputStream());

        String decryptedMsg = dis.readUTF();
        System.out.println("Decrypted Msg:" +decryptedMsg);

        String plainText=Cipher.decrypt(decryptedMsg,3);

        System.out.println("Received : " + plainText);

        dis.close();
        s.close();
        ss.close();
    }
}
