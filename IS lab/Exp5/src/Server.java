import java.io.*;
import java.net.*;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

public class Server {

    public static void main(String[] args)
            throws Exception {

        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);
            System.out.println("Waiting for client connection...\n");

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            // Setup input stream to receive objects
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            // 1. Receive the Public Key, Message, and Signature
            PublicKey publicKey = (PublicKey) ois.readObject();
            String receivedMessage = (String) ois.readObject();
            byte[] signatureBytes = (byte[]) ois.readObject();

            // Print received values
            System.out.println("--- RECEIVED DATA ---");
            System.out.println("Public Key (Base64): " + Base64.getEncoder().encodeToString(publicKey.getEncoded()));
            System.out.println("Message: " + receivedMessage);
            System.out.println("Signature (Base64): " + Base64.getEncoder().encodeToString(signatureBytes));
            System.out.println("---------------------\n");

            // 2. Initialize Signature object for VERIFICATION using the Public Key
            Signature signature = Signature.getInstance("SHA256withDSA");
            signature.initVerify(publicKey);

            // 3. Demonstrate VALID scenario
            System.out.println("--- SCENARIO 1: Validating the original message ---");
            signature.update(receivedMessage.getBytes()); // Load the received message
            boolean isOriginalValid = signature.verify(signatureBytes); // Verify against signature
            System.out.println("Result: Is the signature valid? -> " + (isOriginalValid ? "YES (VALID)" : "NO (INVALID)"));
            System.out.println();

            // 4. Demonstrate INVALID scenario (Tampering with the message)
            System.out.println("--- SCENARIO 2: Validating a tampered message ---");
            String tamperedMessage = receivedMessage + " send it to darth (fake data added)";
            System.out.println("Tampered Message: " + tamperedMessage);

            // Note: We don't need to re-initiate the key, just update with new data
            signature.initVerify(publicKey);
            signature.update(tamperedMessage.getBytes()); // Load the tampered message
            boolean isTamperedValid = signature.verify(signatureBytes); // Verify against original signature
            System.out.println("Result: Is the signature valid? -> " + (isTamperedValid ? "YES (VALID)" : "NO (INVALID)"));

            // Clean up
            ois.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}