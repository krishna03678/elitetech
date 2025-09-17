import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 1234);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader kb = new BufferedReader(new InputStreamReader(System.in));

        new Thread(() -> {
            String msg;
            try {
                while ((msg = in.readLine()) != null) System.out.println(msg);
            } catch (Exception e) {}
        }).start();

        String line;
        while ((line = kb.readLine()) != null) out.println(line);
    }
}
