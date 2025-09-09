import java.net.InetAddress;
import java.net.Socket;
import java.io.*;
import java.net.UnknownHostException;

public class Client {
  public void run() throws UnknownHostException, IOException {
    int port = 8010;
    InetAddress address = InetAddress.getByName("localhost");
    Socket socket = new Socket(address, port);
    PrintWriter toSocket = new PrintWriter(socket.getOutputStream());
    BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    toSocket.println("Hello from client");
    String line = fromSocket.readLine();
    System.out.println("Response from socket: " + line);
    socket.close();
    fromSocket.close();
    toSocket.close();
  }

  public static void main(String[] args) {
    Client client = new Client();
    try {
      client.run();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
