import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss =
                new ServerSocket(3000);

        Socket s = ss.accept();

        DataInputStream dis =
                new DataInputStream(s.getInputStream());

        String recievedMsg=dis.readUTF();
        String recievedhash=dis.readUTF();

        String serverhash=Hash.getHash(recievedMsg);

        System.out.println("Received data->"+recievedMsg);
        System.out.println("Received hash->"+recievedhash);
        System.out.println("Calculated Hash->"+serverhash);

        if(recievedhash.equals(serverhash))
            System.out.println("Integrity Verified");
        else
            System.out.println("Tampering Detected");

        dis.close();
        s.close();
        ss.close();

    }
}
