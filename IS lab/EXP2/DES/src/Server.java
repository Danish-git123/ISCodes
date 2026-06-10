import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started...");

        Socket s = ss.accept();
        System.out.println("Client Connected");

        DataInputStream dis = new DataInputStream(s.getInputStream());

        String encryptedMsg = dis.readUTF();
        DESUtil d=new DESUtil();
        String DecryptedMsg=d.decrypt(encryptedMsg);
        System.out.println("Decrypted msg is ->"+DecryptedMsg);

        System.out.println("Received : " + DecryptedMsg);

        dis.close();
        s.close();
        ss.close();
    }
}