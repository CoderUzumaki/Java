// server.java
import java.net.*;
import java.io.*;
import java.util.Date;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server started");

        while (true) {
            Socket s = server.accept();

            new Thread(() -> {
                try {
                    PrintWriter out = new PrintWriter(
                        s.getOutputStream(), true);

                    out.println(new Date());
                    s.close();
                } catch (IOException e) {}
            }).start();
        }
    }
}


// client.java
import java.net.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        Scanner in = new Scanner(s.getInputStream());

        System.out.println("Server Time: " + in.nextLine());
        s.close();
    }
}
