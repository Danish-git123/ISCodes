import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket s=new Socket("localhost",3000);
//        DataInputStream dis=new DataInputStream(s.getInputStream());
        DataOutputStream dos=new DataOutputStream(s.getOutputStream());
        String exampaper="Java Internal Exam";
        String hash=Hash.getHash(exampaper);
        dos.writeUTF(exampaper);
        dos.writeUTF(hash);
        System.out.println("Data Sent");
        System.out.println("Hash Sent : " + hash);

        dos.close();
        s.close();
    }
}
