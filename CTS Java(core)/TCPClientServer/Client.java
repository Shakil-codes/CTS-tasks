package TCPClientServer;
import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args)
            throws Exception {

        Socket clientSocket =
                new Socket(
                        "localhost",
                        5000);

        DataInputStream inputStream =
                new DataInputStream(
                        clientSocket.getInputStream());

        DataOutputStream outputStream =
                new DataOutputStream(
                        clientSocket.getOutputStream());

        outputStream.writeUTF("Hello Server");

        System.out.println(
                inputStream.readUTF());

        clientSocket.close();
    }
}
