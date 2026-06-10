import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {

        int p = 23;
        int g = 5;
        int b = 15; // client private key

        Socket s = new Socket("localhost", 5000);

        DataInputStream dis =
                new DataInputStream(s.getInputStream());

        DataOutputStream dos =
                new DataOutputStream(s.getOutputStream());

        // Receive server public key
        int A = Integer.parseInt(dis.readUTF());

        int B = (int) Math.pow(g, b) % p;

        // Send client public key
        dos.writeUTF(String.valueOf(B));

        int secret = (int) Math.pow(A, b) % p;

        System.out.println("Shared Key = " + secret);

        s.close();
    }
}