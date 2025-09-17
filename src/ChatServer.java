import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    static Vector<ClientHandler> clients = new Vector<>();
    static int clientCount = 1;

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(1234);
        System.out.println("Server started on port 1234...");
        while (true) {
            Socket s = ss.accept();
            String username = "Client" + clientCount++;
            ClientHandler ch = new ClientHandler(s, username);
            clients.add(ch);
            new Thread(ch).start();
            System.out.println(username + " connected.");
        }
    }
}

class ClientHandler implements Runnable {
    Socket s;
    BufferedReader in;
    PrintWriter out;
    String username;

    public ClientHandler(Socket s, String username) throws Exception {
        this.s = s;
        this.username = username;
        in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        out = new PrintWriter(s.getOutputStream(), true);
        out.println("Welcome " + username + "! You are connected.");
    }

    public void run() {
        String msg;
        try {
            while ((msg = in.readLine()) != null) {
                String formatted = username + ": " + msg;
                for (ClientHandler c : ChatServer.clients) {
                    if (c != this) c.out.println(formatted);
                }
                System.out.println(formatted); 
            }
        } catch (Exception e) {}
    }
}
