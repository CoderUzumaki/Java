// Server.java
import java.net.*;
import java.io.*;
import java.util.concurrent.*;

class Server {
    static CopyOnWriteArrayList<PrintWriter> clients =
        new CopyOnWriteArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Chat server started");

        while (true) {
            Socket s = server.accept();

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));
                    PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                    clients.add(out);

                    String msg;
                    while ((msg = in.readLine()) != null)
                        for (PrintWriter c : clients)
                            if (c != out) c.println(msg);

                    clients.remove(out);
                    s.close();
                } catch (Exception e) {}
            }).start();
        }
    }
}


// Client.java
import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        Scanner in = new Scanner(s.getInputStream());
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        new Thread(() -> {
            while (in.hasNextLine())
                System.out.println(in.nextLine());
        }).start();

        while (sc.hasNextLine())
            out.println(sc.nextLine());
    }
}
