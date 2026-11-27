// Calculator.java
import java.rmi.*;

public interface Calculator extends Remote {
    int add(int a, int b) throws RemoteException;
}

// Server.java
import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;

public class Server extends UnicastRemoteObject implements Calculator {

    Server() throws RemoteException {}

    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) throws Exception {
        LocateRegistry.createRegistry(1099);
        Naming.rebind("Calculator", new Server());
        System.out.println("Server is running...");
    }
}

// Client.java
import java.rmi.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Calculator c = (Calculator)
            Naming.lookup("rmi://localhost/Calculator");

        System.out.println("Sum: " + c.add(10, 20));
    }
}
