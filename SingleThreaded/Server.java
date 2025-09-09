import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Server {

    public void run() throws IOException {
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);
        while (true) {
            try {
                // Server logic here, e.g., accept connections
                System.out.println("Server is listening on port:" + port);
                Socket acceeptedConnection = socket.accept();
                System.out.println("Connection accepeted from client" + acceeptedConnection.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceeptedConnection.getOutputStream());
                BufferedReader fromClient = new BufferedReader(
                        new InputStreamReader(acceeptedConnection.getInputStream()));
                toClient.println("Hello form Server");
                toClient.close();
                fromClient.close();
                acceeptedConnection.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

    }

    public static void main(String[] args) {

        Server server = new Server();
        try {
            server.run();
        } catch (Exception ex) {
            // TODO: handle exception
            ex.printStackTrace();
        }
    }
}
