import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        int p = 23;
        int g = 5;
        int a = 6; // server private key

        int A = (int) Math.pow(g, a) % p;

        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();

        DataInputStream dis =
                new DataInputStream(s.getInputStream());

        DataOutputStream dos =
                new DataOutputStream(s.getOutputStream());

        // Send server public key
        dos.writeUTF(String.valueOf(A));

        // Receive client public key
        int B = Integer.parseInt(dis.readUTF());

        int secret = (int) Math.pow(B, a) % p;

        System.out.println("Shared Key = " + secret);

        s.close();
        ss.close();
    }
}