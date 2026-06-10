import java.io.*;
import java.net.*;
import java.security.*;
import java.util.Base64;

public class Client {

    public static void main(String[] args)
            throws Exception {

        String serverAddress = "localhost";
        int port = 5000;
        String originalMessage = "Hello Server, this is a highly confidential transaction of $10,000.";

        try {
            System.out.println("--- STEP 1: Key Generation ---");
            // Generate RSA Key Pair (Public and Private Key)
            KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("DSA");
            keyPairGen.initialize(2048); // 2048-bit key size is standard
            KeyPair keyPair = keyPairGen.generateKeyPair();
            PrivateKey privateKey = keyPair.getPrivate();
            PublicKey publicKey = keyPair.getPublic();

            // Print the generated keys in Base64 format so you can see them
            System.out.println("Private Key Generated (Base64 format): \n" + Base64.getEncoder().encodeToString(privateKey.getEncoded()).substring(0, 50) + "...\n");
            System.out.println("Public Key Generated (Base64 format): \n" + Base64.getEncoder().encodeToString(publicKey.getEncoded()) + "\n");

            System.out.println("--- STEP 2: Signing the Message ---");
            System.out.println("Original Message: " + originalMessage);

            // Initialize Signature object for SIGNING using the Private Key
            Signature signature = Signature.getInstance("SHA256withDSA");
            signature.initSign(privateKey);

            // Supply the data to be signed
            signature.update(originalMessage.getBytes());

            // Generate the signature
            byte[] signatureBytes = signature.sign();
            System.out.println("Digital Signature Generated (Base64 format): \n" + Base64.getEncoder().encodeToString(signatureBytes) + "\n");

            System.out.println("--- STEP 3: Sending to Server ---");
            // Connect to the server
            Socket socket = new Socket(serverAddress, port);
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());

            // Send the Public Key, Message, and Signature to the server
            oos.writeObject(publicKey);
            oos.writeObject(originalMessage);
            oos.writeObject(signatureBytes);
            oos.flush();

            System.out.println("Data sent successfully. Closing connection.");

            // Clean up
            oos.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}