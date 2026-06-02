package TCPClientServer;
import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args)
            throws Exception {

        ServerSocket serverSocket =
                new ServerSocket(5000);

        System.out.println("Waiting...");

        Socket clientSocket =
                serverSocket.accept();

        DataInputStream inputStream =
                new DataInputStream(
                        clientSocket.getInputStream());

        DataOutputStream outputStream =
                new DataOutputStream(
                        clientSocket.getOutputStream());

        System.out.println(
                "Client: " +
                        inputStream.readUTF());

        outputStream.writeUTF(
                "Hello Client");

        clientSocket.close();
        serverSocket.close();
    }
}
