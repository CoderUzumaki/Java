// Calculator.idl
module Calc {
    interface Calculator {
        long add(in long a, in long b);
    };
};

// Server.java
import Calc.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;

class CalculatorImpl extends CalculatorPOA {
    public int add(int a, int b) {
        return a + b;
    }
}

public class Server {
    public static void main(String[] args) throws Exception {
        ORB orb = ORB.init(args, null);

        POA poa = POAHelper.narrow(
            orb.resolve_initial_references("RootPOA"));
        poa.the_POAManager().activate();

        NamingContextExt nc = NamingContextExtHelper.narrow(
            orb.resolve_initial_references("NameService"));

        nc.rebind(nc.to_name("Calculator"),
            poa.servant_to_reference(new CalculatorImpl()));

        System.out.println("Server is running...");
        orb.run();
    }
}

// Client.java
import Calc.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class Client {
    public static void main(String[] args) throws Exception {
        ORB orb = ORB.init(args, null);

        NamingContextExt nc = NamingContextExtHelper.narrow(
            orb.resolve_initial_references("NameService"));

        Calculator c = CalculatorHelper.narrow(
            nc.resolve_str("Calculator"));

        System.out.println("Sum: " + c.add(10, 20));
    }
}


// Running Instructions:
// 1. idlj -fall Calculator.idl
// 2. javac Calc/*.java Server.java Client.java
// 3. orbd -ORBInitialPort 1050   (Terminal 01)
// 4. java Server -ORBInitialPort 1050 -ORBInitialHost localhost    (Terminal 02)
// 5. java Client -ORBInitialPort 1050 -ORBInitialHost localhost    (Terminal 03)
