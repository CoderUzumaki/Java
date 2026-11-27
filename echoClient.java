// Server.java
import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server started...");

        while (true) {
            Socket socket = server.accept();

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                    PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                    String msg;
                    while ((msg = in.readLine()) != null) {
                        out.println("Echo: " + msg);
                    }

                    socket.close();
                } catch (IOException e) {
                    System.out.println(e);
                }
            }).start();
        }
    }
}



// Client.java
import java.net.*;
import java.io.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        while (true) {
            String msg = sc.nextLine();
            if (msg.equals("exit")) break;

            out.println(msg);
            System.out.println(in.readLine());
        }

        socket.close();
    }
}
