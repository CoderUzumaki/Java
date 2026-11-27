// server.java
import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        Socket s = server.accept();

        // Configure socket options
        s.setKeepAlive(true);
        s.setSoLinger(true, 5);
        s.setSendBufferSize(8192);
        s.setReceiveBufferSize(8192);
        s.setTcpNoDelay(true);

        // Test socket options
        System.out.println("SO_KEEPALIVE: " + s.getKeepAlive());
        System.out.println("SO_LINGER: " + s.getSoLinger());
        System.out.println("SO_SNDBUF: " + s.getSendBufferSize());
        System.out.println("SO_RCVBUF: " + s.getReceiveBufferSize());
        System.out.println("TCP_NODELAY: " + s.getTcpNoDelay());

        s.close();
        server.close();
    }
}


// client.java
import java.net.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        System.out.println("Connected to server");
        s.close();
    }
}
